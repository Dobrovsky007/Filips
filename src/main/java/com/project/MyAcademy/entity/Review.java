package com.project.MyAcademy.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "review")
@Getter
@Setter
@ToString(exclude = {"course"})
@EqualsAndHashCode(exclude = {"course"})
@AllArgsConstructor
@NoArgsConstructor
public class Review {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "comment")
    private String comment;

    @ManyToOne(cascade = {CascadeType.DETACH, CascadeType.MERGE, 
                          CascadeType.PERSIST, CascadeType.REFRESH})
    @JoinColumn(name = "course_id")
    @JsonIgnoreProperties("reviews")
    private Course course;
}
