package com.deisfansha.si_amto.repository.amto;

import com.deisfansha.si_amto.model.amto.SubjectAmto;
import com.deisfansha.si_amto.model.amto.SubjectAmtoMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectMappingRepository extends JpaRepository<SubjectAmtoMapping, Long> {
    List<SubjectAmtoMapping> findBySubjectId(Long id);
    boolean existsBySubjectAmtoIdAndActiveTrue(Long id);
    List<SubjectAmtoMapping> findBySubjectAmtoIdAndActiveTrue(Long id);

}
