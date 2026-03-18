package com.deisfansha.si_amto.model.amto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_subject_amto")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectAmto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String subjectCode;
    private String name;
    private int theory;
    private int practice;
    private Boolean active;


}
