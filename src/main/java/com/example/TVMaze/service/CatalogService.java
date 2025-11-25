package com.example.TVMaze.service;

import com.example.TVMaze.domain.*;
import com.example.TVMaze.dto.TvMazeDto;
import com.example.TVMaze.dto.request.SeriesRequestDto;
import com.example.TVMaze.dto.response.SeriesResponseDto;
import com.example.TVMaze.repository.*;
import com.example.TVMaze.util.SortUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CatalogService {

    private final SeriesRepository seriesRepository;
    private final EpisodeRepository episodeRepository;
    private final PersonRepository personRepository;
    private final GenreRepository genreRepository;
    private final CastParticipationRepository castParticipationRepository;
    private final TvMazeService tvMazeService;

    public CatalogService(SeriesRepository seriesRepository, EpisodeRepository episodeRepository,
            PersonRepository personRepository, GenreRepository genreRepository,
            CastParticipationRepository castParticipationRepository, TvMazeService tvMazeService) {
        this.seriesRepository = seriesRepository;
        this.episodeRepository = episodeRepository;
        this.personRepository = personRepository;
        this.genreRepository = genreRepository;
        this.castParticipationRepository = castParticipationRepository;
        this.tvMazeService = tvMazeService;
    }

    @Transactional
    public SeriesResponseDto importSeries(Long externalId) throws IOException, InterruptedException {
        Optional<Series> existing = seriesRepository.findByExternalId(externalId);
        if (existing.isPresent()) {
            return toDto(existing.get());
        }

        TvMazeDto.Show showDto = tvMazeService.getShow(externalId);
        Series series = new Series();
        series.setExternalId(showDto.getId());
        series.setName(showDto.getName());
        series.setLanguage(showDto.getLanguage());
        series.setStatus(showDto.getStatus());
        series.setSummary(cleanHtml(showDto.getSummary()));
        series.setRating(showDto.getRating() != null ? showDto.getRating().getAverage() : null);
        series.setPremiered(parseDate(showDto.getPremiered()));
        series.setEnded(parseDate(showDto.getEnded()));

        // Genres
        if (showDto.getGenres() != null) {
            for (String genreName : showDto.getGenres()) {
                Genre genre = genreRepository.findByName(genreName)
                        .orElseGet(() -> genreRepository.save(new Genre(genreName)));
                series.getGenres().add(genre);
            }
        }

        series = seriesRepository.save(series);

        // Episodes
        List<TvMazeDto.Episode> episodesDto = tvMazeService.getEpisodes(externalId);
        if (episodesDto != null) {
            for (TvMazeDto.Episode epDto : episodesDto) {
                Episode episode = new Episode();
                episode.setExternalId(epDto.getId());
                episode.setName(epDto.getName());
                episode.setSeason(epDto.getSeason());
                episode.setNumber(epDto.getNumber());
                episode.setAirdate(parseDate(epDto.getAirdate()));
                episode.setRuntime(epDto.getRuntime());
                episode.setSeries(series);
                series.getEpisodes().add(episode);
            }
        }

        // Cast
        List<TvMazeDto.CastCredit> castDto = tvMazeService.getCast(externalId);
        if (castDto != null) {
            for (TvMazeDto.CastCredit credit : castDto) {
                TvMazeDto.Person personDto = credit.getPerson();
                Person person = personRepository.findByExternalId(personDto.getId())
                        .orElseGet(() -> {
                            Person p = new Person();
                            p.setExternalId(personDto.getId());
                            p.setName(personDto.getName());
                            if (personDto.getCountry() != null) {
                                p.setCountry(personDto.getCountry().getName());
                            }
                            p.setBirthday(parseDate(personDto.getBirthday()));
                            return personRepository.save(p);
                        });

                CastParticipation participation = new CastParticipation();
                participation.setSeries(series);
                participation.setPerson(person);
                participation
                        .setCharacterName(credit.getCharacter() != null ? credit.getCharacter().getName() : "Unknown");

                series.getCast().add(participation);
            }
        }

        return toDto(seriesRepository.save(series));
    }

    public org.springframework.data.domain.Page<SeriesResponseDto> listAll(
            org.springframework.data.domain.Pageable pageable) {
        org.springframework.data.domain.Page<Series> page = seriesRepository.findAll(pageable);
        // Note: QuickSort is not applicable here as we are relying on Database
        // pagination.
        // If sorting is needed, it should be passed in Pageable.
        return page.map(this::toDto);
    }

    public Optional<SeriesResponseDto> getDetails(Long id) {
        return seriesRepository.findById(id).map(this::toDto);
    }

    @Transactional
    public void deleteSeries(Long id) {
        seriesRepository.deleteById(id);
    }

    @Transactional
    public SeriesResponseDto updateSeries(Long id, SeriesRequestDto requestDto) {
        return seriesRepository.findById(id).map(s -> {
            s.setName(requestDto.getName());
            if (requestDto.getStatus() != null)
                s.setStatus(requestDto.getStatus());
            if (requestDto.getRating() != null)
                s.setRating(requestDto.getRating());
            return toDto(seriesRepository.save(s));
        }).orElseThrow(() -> new RuntimeException("Series not found"));
    }

    private SeriesResponseDto toDto(Series series) {
        SeriesResponseDto dto = new SeriesResponseDto();
        dto.setId(series.getId());
        dto.setExternalId(series.getExternalId());
        dto.setName(series.getName());
        dto.setLanguage(series.getLanguage());
        dto.setStatus(series.getStatus());
        dto.setSummary(series.getSummary());
        dto.setRating(series.getRating());
        dto.setPremiered(series.getPremiered());
        dto.setEnded(series.getEnded());

        dto.setGenres(series.getGenres().stream().map(Genre::getName).collect(Collectors.toSet()));

        dto.setEpisodes(series.getEpisodes().stream().map(e -> {
            SeriesResponseDto.EpisodeDto epDto = new SeriesResponseDto.EpisodeDto();
            epDto.setId(e.getId());
            epDto.setSeason(e.getSeason());
            epDto.setNumber(e.getNumber());
            epDto.setName(e.getName());
            epDto.setAirdate(e.getAirdate());
            return epDto;
        }).collect(Collectors.toList()));

        dto.setCast(series.getCast().stream().map(c -> {
            SeriesResponseDto.CastDto castDto = new SeriesResponseDto.CastDto();
            castDto.setPersonId(c.getPerson().getId());
            castDto.setPersonName(c.getPerson().getName());
            castDto.setCharacterName(c.getCharacterName());
            return castDto;
        }).collect(Collectors.toList()));

        return dto;
    }

    private String cleanHtml(String html) {
        if (html == null)
            return null;
        return html.replaceAll("<[^>]*>", "");
    }

    private LocalDate parseDate(String date) {
        if (date == null || date.isEmpty())
            return null;
        try {
            return LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
