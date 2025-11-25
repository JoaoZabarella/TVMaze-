package com.example.TVMaze.dto;

import lombok.Data;

import java.util.List;

public class TvMazeDto {

    @Data
    public static class ShowSearchResponse {
        private Double score;
        private Show show;
    }

    @Data
    public static class Show {
        private Long id;
        private String name;
        private String language;
        private String status;
        private String summary;
        private Rating rating;
        private String premiered;
        private String ended;
        private List<String> genres;
    }

    @Data
    public static class Rating {
        private Double average;
    }

    @Data
    public static class Episode {
        private Long id;
        private String name;
        private Integer season;
        private Integer number;
        private String airdate;
        private Integer runtime;
    }

    @Data
    public static class CastCredit {
        private Person person;
        private Character character;
    }

    @Data
    public static class Person {
        private Long id;
        private String name;
        private Country country;
        private String birthday;
    }

    @Data
    public static class Country {
        private String name;
    }

    @Data
    public static class Character {
        private String name;
    }
}
