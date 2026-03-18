package com.deisfansha.si_amto.model.amto;

import com.deisfansha.si_amto.model.Student;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "t_transcript_amto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TranscriptAmto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "license_id")
    private License license;

    private LocalDate createdDate;

    private Boolean active = true;
}
