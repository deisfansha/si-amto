package com.deisfansha.si_amto.service.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.dtoRequest.BatchCurriDet;
import com.deisfansha.si_amto.model.Subject;
import com.deisfansha.si_amto.model.amto.SubjectAmto;
import com.deisfansha.si_amto.model.amto.SubjectAmtoMapping;
import com.deisfansha.si_amto.repository.SubjectRepository;
import com.deisfansha.si_amto.repository.amto.SubjectAmtoRepository;
import com.deisfansha.si_amto.repository.amto.SubjectMappingRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SubjectMappingService {
    @Autowired
    private SubjectMappingRepository smRepo;
    @Autowired
    private SubjectAmtoRepository saRepo;
    @Autowired
    private SubjectRepository sRepo;

    @Transactional
    public ApiResponse createBatchSubjectMapping(Long subjectAmtoId, BatchCurriDet subjects){

        SubjectAmto subjectAmto = saRepo.findById(subjectAmtoId)
                .orElseThrow(() -> new RuntimeException("Subject AMTO not found"));

        List<SubjectAmtoMapping> saved = new ArrayList<>();

        for(Long subjectId : subjects.getSubjectIds()){

            Subject subject = sRepo.findById(subjectId)
                    .orElseThrow(() -> new RuntimeException("Subject not found"));

            SubjectAmtoMapping mapping = new SubjectAmtoMapping();
            mapping.setSubjectAmto(subjectAmto);
            mapping.setSubject(subject);
            mapping.setActive(true);

            saved.add(smRepo.save(mapping));
        }

        return new ApiResponse(
                "Subject AMTO mapping created successfully",
                saved,
                true
        );
    }

    @Transactional
    public ApiResponse copySubjectAmto(Long fromSubjectAmtoId, Long toSubjectAmtoId){

        SubjectAmto from = saRepo.findById(fromSubjectAmtoId)
                .orElseThrow(() -> new RuntimeException("Source Subject AMTO not found"));

        SubjectAmto to = saRepo.findById(toSubjectAmtoId)
                .orElseThrow(() -> new RuntimeException("Target Subject AMTO not found"));

        boolean targetHasMapping =
                smRepo.existsBySubjectAmtoIdAndActiveTrue(toSubjectAmtoId);

        if(targetHasMapping){
            return new ApiResponse(
                    "Target Subject AMTO must be empty before copying",
                    null,
                    false
            );
        }

        List<SubjectAmtoMapping> sourceMappings =
                smRepo.findBySubjectAmtoIdAndActiveTrue(fromSubjectAmtoId);

        if(sourceMappings.isEmpty()){
            return new ApiResponse(
                    "Source Subject AMTO has no mapping",
                    null,
                    false
            );
        }

        List<SubjectAmtoMapping> copied = new ArrayList<>();

        for(SubjectAmtoMapping m : sourceMappings){

            SubjectAmtoMapping entity = new SubjectAmtoMapping();
            entity.setSubjectAmto(to);
            entity.setSubject(m.getSubject());
            entity.setActive(true);

            copied.add(entity);
        }

        smRepo.saveAll(copied);

        return new ApiResponse(
                "Subject AMTO mapping copied successfully",
                copied,
                true
        );
    }


    @Transactional
    public ApiResponse updateActive(Long id){

        SubjectAmtoMapping entity = smRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Mapping not found"));

        entity.setActive(false);

        smRepo.save(entity);

        return new ApiResponse(
                "Mapping set to inactive",
                entity,
                true
        );
    }

//    @Transactional
//    public ApiResponse deleteMapping(Long id){
//
//        SubjectAmtoMapping entity = smRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Mapping not found"));
//
//        Long subjectAmtoId = entity.getSubjectAmto().getId();
//
//        boolean used = transcriptAmtoDetailRepo
//                .existsBySubjectAmtoId(subjectAmtoId);
//
//        if(used){
//
//            entity.setActive(false);
//            smRepo.save(entity);
//
//            return new ApiResponse(
//                    "Mapping already used in transcript AMTO, set to inactive",
//                    null,
//                    true
//            );
//
//        }else{
//
//            smRepo.delete(entity);
//
//            return new ApiResponse(
//                    "Mapping deleted successfully",
//                    null,
//                    true
//            );
//        }
//    }
}
