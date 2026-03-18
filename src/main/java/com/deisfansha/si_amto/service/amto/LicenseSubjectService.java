package com.deisfansha.si_amto.service.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.MessageContains;
import com.deisfansha.si_amto.dtoRequest.BatchLicenseSubject;
import com.deisfansha.si_amto.model.amto.License;
import com.deisfansha.si_amto.model.amto.LicenseSubject;
import com.deisfansha.si_amto.model.amto.SubjectAmto;
import com.deisfansha.si_amto.repository.amto.LicenseRepository;
import com.deisfansha.si_amto.repository.amto.LicenseSubjectRepository;
import com.deisfansha.si_amto.repository.amto.SubjectAmtoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LicenseSubjectService {
    @Autowired
    private LicenseSubjectRepository lsRepo;
    @Autowired
    private LicenseRepository lRepo;
    @Autowired
    private SubjectAmtoRepository sRepo;

    @Transactional
    public ApiResponse createBatch(Long id, BatchLicenseSubject request){

        License license = lRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("License not found"));

        List<LicenseSubject> savedData = new ArrayList<>();

        for(Long subjectId : request.getSubjectIds()){

            SubjectAmto subject = sRepo.findById(subjectId)
                    .orElseThrow(() -> new RuntimeException("Subject not found"));

            LicenseSubject entity = new LicenseSubject();
            entity.setLicense(license);
            entity.setSubjectAmto(subject);
            entity.setActive(true);

            LicenseSubject saved = lsRepo.save(entity);
            savedData.add(saved);
        }
        return new ApiResponse(
                "Batch subject license created successfully",
                savedData,
                true
        );

    }

    @Transactional
    public ApiResponse updateActive(Long id, Boolean active){

        LicenseSubject entity = lsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Data not found"));

        entity.setActive(active);

        LicenseSubject updated = lsRepo.save(entity);

        return new ApiResponse(
                "License subject active status updated",
                updated,
                true
        );
    }

    @Transactional
    public ApiResponse copySubject(Long fromLicenseId, Long toLicenseId){

        License from = lRepo.findById(fromLicenseId)
                .orElseThrow(() -> new RuntimeException("Source license not found"));

        License to = lRepo.findById(toLicenseId)
                .orElseThrow(() -> new RuntimeException("Target license not found"));

        boolean targetHasSubject =
                lsRepo.existsByLicenseIdAndActiveTrue(toLicenseId);

        if(targetHasSubject){
            return new ApiResponse(
                    "Target license must be empty before copying subjects",
                    null,
                    false
            );
        }

        List<LicenseSubject> sourceSubjects =
                lsRepo.findByLicenseIdAndActiveTrue(fromLicenseId);

        List<LicenseSubject> copied = new ArrayList<>();

        for(LicenseSubject ls : sourceSubjects){

            LicenseSubject entity = new LicenseSubject();
            entity.setLicense(to);
            entity.setSubjectAmto(ls.getSubjectAmto());
            entity.setActive(true);

            copied.add(entity);
        }

        lsRepo.saveAll(copied);

        return new ApiResponse(
                "Subjects copied successfully",
                copied,
                true
        );
    }

//    @Transactional
//    public ApiResponse deleteSubject(Long id){
//
//        LicenseSubject entity = lsRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Data not found"));
//
//        Long subjectId = entity.getSubjectAmto().getId();
//
//        boolean used = transcriptDetailRepo.existsBySubjectAmtoId(subjectId);
//
//        if(used){
//
//            entity.setActive(false);
//            lsRepo.save(entity);
//
//            return new ApiResponse(
//                    "Subject already used in transcript, set to inactive",
//                    null,
//                    true
//            );
//
//        }else{
//
//            lsRepo.delete(entity);
//
//            return new ApiResponse(
//                    "Subject deleted successfully",
//                    null,
//                    true
//            );
//        }
//    }
}
