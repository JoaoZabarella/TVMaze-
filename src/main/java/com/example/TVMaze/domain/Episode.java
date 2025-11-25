package com.example.TVMaze.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "series")
@EqualsAndHashCode(exclude = "series")
public class Episode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private Long externalId;

    @ManyToOne
    @JoinColumn(name = "series_id", nullable = false)
    @JsonIgnore
    private Series series;

    private Integer season;
    private Integer number;
    private String name;
    private LocalDate airdate;
    private Integer runtime;
}
