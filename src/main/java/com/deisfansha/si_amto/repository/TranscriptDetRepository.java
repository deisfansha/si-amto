package com.deisfansha.si_amto.repository;

import com.deisfansha.si_amto.model.TranscriptDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TranscriptDetRepository extends JpaRepository<TranscriptDetail, Long> {
    boolean existsBySubjectId(Long subjectId);
    boolean existsByTranscriptIdAndSubjectId(Long transcriptId, Long subjectId);
    Optional<TranscriptDetail> findByTranscriptIdAndSubjectId(
            Long transcriptId,
            Long subjectId
    );
    @Query("""
        SELECT td.score
        FROM TranscriptDetail td
        WHERE td.transcript.student.id = :studentId
        AND td.subject.id = :subjectId
    """)
    Double findScoreByStudentIdAndSubjectId(Long studentId, Long subjectId);
    List<TranscriptDetail> findByTranscriptId(Long id);
//    List<TranscriptDetail> findByTranscriptIdOrderBySubject_SemesterAsc(Long Id);
}
