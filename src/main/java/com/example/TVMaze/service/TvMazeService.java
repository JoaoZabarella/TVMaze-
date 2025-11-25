package com.example.TVMaze.service;

import com.example.TVMaze.dto.TvMazeDto;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

@Service
public class TvMazeService {

    private final HttpClient httpClient;
    private final Gson gson;
    private static final String BASE_URL = "https://api.tvmaze.com";

    public TvMazeService() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public TvMazeDto.Show getShow(Long showId) throws IOException, InterruptedException {
        String url = BASE_URL + "/shows/" + showId;
        String json = fetchJson(url);
        return gson.fromJson(json, TvMazeDto.Show.class);
    }

    public List<TvMazeDto.ShowSearchResponse> searchShows(String query) throws IOException, InterruptedException {
        String url = BASE_URL + "/search/shows?q=" + query.replace(" ", "%20");
        String json = fetchJson(url);
        Type listType = new TypeToken<ArrayList<TvMazeDto.ShowSearchResponse>>() {
        }.getType();
        return gson.fromJson(json, listType);
    }

    public List<TvMazeDto.Episode> getEpisodes(Long showId) throws IOException, InterruptedException {
        String url = BASE_URL + "/shows/" + showId + "/episodes";
        String json = fetchJson(url);
        Type listType = new TypeToken<ArrayList<TvMazeDto.Episode>>() {
        }.getType();
        return gson.fromJson(json, listType);
    }

    public List<TvMazeDto.CastCredit> getCast(Long showId) throws IOException, InterruptedException {
        String url = BASE_URL + "/shows/" + showId + "/cast";
        String json = fetchJson(url);
        Type listType = new TypeToken<ArrayList<TvMazeDto.CastCredit>>() {
        }.getType();
        return gson.fromJson(json, listType);
    }

    private String fetchJson(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new RuntimeException("Failed to fetch data from TVMaze: " + response.statusCode());
        }
        return response.body();
    }
}
