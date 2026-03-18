package com.deisfansha.si_amto.repository.amto;

import com.deisfansha.si_amto.model.amto.TranscriptAmto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TranscriptAmtoRepository extends JpaRepository<TranscriptAmto, Long> {
    boolean existsByStudentIdAndLicenseId(Long studentId, Long licenseId);
}
