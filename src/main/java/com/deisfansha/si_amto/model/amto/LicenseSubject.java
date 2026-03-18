package com.deisfansha.si_amto.model.amto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_license_subject")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LicenseSubject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "license_id", nullable = false)
    private License license;

    @ManyToOne
    @JoinColumn(name = "subject_amto_id", nullable = false)
    private SubjectAmto subjectAmto;

    // untuk urutan pada transkrip
    private Integer sequenceNumber;
    private Boolean active = true;
}
