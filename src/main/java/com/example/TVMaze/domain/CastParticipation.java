package com.example.TVMaze.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "series")
@EqualsAndHashCode(exclude = "series")
public class CastParticipation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "series_id", nullable = false)
    @JsonIgnore
    private Series series;

    @ManyToOne
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;

    private String characterName;
}
