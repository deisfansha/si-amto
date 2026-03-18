package com.deisfansha.si_amto.model.amto;

import com.deisfansha.si_amto.model.Subject;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_subject_amto_mapping")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectAmtoMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "subject_amto_id")
    private SubjectAmto subjectAmto;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    private Boolean active;

}
