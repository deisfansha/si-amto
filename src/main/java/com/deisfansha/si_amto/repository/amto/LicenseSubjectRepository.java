package com.deisfansha.si_amto.repository.amto;

import com.deisfansha.si_amto.model.amto.LicenseSubject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LicenseSubjectRepository extends JpaRepository<LicenseSubject, Long> {
    List<LicenseSubject> findByLicenseId(Long licenseId);
    boolean existsByLicenseIdAndActiveTrue(Long id);
    List<LicenseSubject> findByLicenseIdAndActiveTrue(Long id);
}
