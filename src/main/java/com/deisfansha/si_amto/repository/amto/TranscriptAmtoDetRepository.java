package com.deisfansha.si_amto.repository.amto;

import com.deisfansha.si_amto.model.amto.TranscriptAmtoDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TranscriptAmtoDetRepository extends JpaRepository<TranscriptAmtoDetail, Long> {
    boolean existsByTranscriptAmtoIdAndSubjectAmtoId(Long transcriptId, Long subjectId);
    List<TranscriptAmtoDetail>findByTranscriptAmtoId(Long id);
}
