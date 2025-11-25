package com.example.TVMaze.dto.response;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Data
public class SeriesResponseDto {
    private Long id;
    private Long externalId;
    private String name;
    private String language;
    private String status;
    private String summary;
    private Double rating;
    private LocalDate premiered;
    private LocalDate ended;
    private Set<String> genres;
    private List<EpisodeDto> episodes;
    private List<CastDto> cast;

    @Data
    public static class EpisodeDto {
        private Long id;
        private Integer season;
        private Integer number;
        private String name;
        private LocalDate airdate;
    }

    @Data
    public static class CastDto {
        private Long personId;
        private String personName;
        private String characterName;
    }
}
