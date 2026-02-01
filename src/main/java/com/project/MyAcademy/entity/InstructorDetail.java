package com.project.MyAcademy.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "instructor_detail")
@Getter
@Setter
@ToString(exclude = {"instructor"})
@EqualsAndHashCode(exclude = {"instructor"})
@AllArgsConstructor
@NoArgsConstructor
public class InstructorDetail {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "youtube_channel")
    private String youtubeChannel;

    @Column(name = "hobby")
    private String hobby;

    @OneToOne(mappedBy = "instructorDetail", cascade = {CascadeType.DETACH, CascadeType.MERGE, 
                                                         CascadeType.PERSIST, CascadeType.REFRESH})
    @JsonIgnoreProperties("instructorDetail")
    private Instructor instructor;
}
