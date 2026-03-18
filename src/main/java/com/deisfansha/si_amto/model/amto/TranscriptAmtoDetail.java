package com.deisfansha.si_amto.model.amto;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_transcript_amto_detail")
@Data
public class TranscriptAmtoDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "transcript_amto_id")
    private TranscriptAmto transcriptAmto;

    @ManyToOne
    @JoinColumn(name = "subject_amto_id")
    private SubjectAmto subjectAmto;

    private Double score;
}
