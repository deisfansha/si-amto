package com.deisfansha.si_amto.repository.amto;

import com.deisfansha.si_amto.model.amto.SubjectAmto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface SubjectAmtoRepository extends JpaRepository<SubjectAmto, Long> {

    List<SubjectAmto> findByActive(boolean active);
    Optional<SubjectAmto> findBySubjectCode(String subjectCode);
    boolean existsBySubjectCode(String code);
}
