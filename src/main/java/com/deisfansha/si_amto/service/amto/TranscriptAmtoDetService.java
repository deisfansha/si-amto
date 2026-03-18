package com.deisfansha.si_amto.service.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.model.amto.*;
import com.deisfansha.si_amto.repository.TranscriptDetRepository;
import com.deisfansha.si_amto.repository.TranscriptRepository;
import com.deisfansha.si_amto.repository.amto.LicenseSubjectRepository;
import com.deisfansha.si_amto.repository.amto.SubjectMappingRepository;
import com.deisfansha.si_amto.repository.amto.TranscriptAmtoDetRepository;
import com.deisfansha.si_amto.repository.amto.TranscriptAmtoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TranscriptAmtoDetService {
    @Autowired
    private TranscriptAmtoDetRepository taDetRepo;
    @Autowired
    private TranscriptAmtoRepository taRepo;
    @Autowired
    private LicenseSubjectRepository lsRepo;
    @Autowired
    private SubjectMappingRepository smRepo;
    @Autowired
    private TranscriptRepository tRepo;
    @Autowired
    private TranscriptDetRepository tDetRepo;

    @Transactional
    public ApiResponse createTranscriptDetail(Long transcriptId){

        TranscriptAmto transcript = taRepo.findById(transcriptId)
                .orElseThrow(() -> new RuntimeException("Transcript not found"));

        Long licenseId = transcript.getLicense().getId();

        List<LicenseSubject> subjects =
                lsRepo.findByLicenseIdAndActiveTrue(licenseId);

        List<TranscriptAmtoDetail> details = new ArrayList<>();

        for(LicenseSubject ls : subjects){

            SubjectAmto subjectAmto = ls.getSubjectAmto();

            boolean exists = taDetRepo.existsByTranscriptAmtoIdAndSubjectAmtoId(transcriptId, subjectAmto.getId());

            if(exists){
                continue;
            }

            Double score = calculateScore(transcript.getStudent().getId(), subjectAmto.getId());

            TranscriptAmtoDetail detail = new TranscriptAmtoDetail();
            detail.setTranscriptAmto(transcript);
            detail.setSubjectAmto(subjectAmto);
            detail.setScore(score);

            details.add(detail);
        }

        taDetRepo.saveAll(details);

        return new ApiResponse(
                "Transcript AMTO detail created",
                details,
                true
        );
    }

    private Double calculateScore(Long studentId, Long subjectAmtoId){

        List<SubjectAmtoMapping> mappings =
                smRepo.findBySubjectAmtoIdAndActiveTrue(subjectAmtoId);

        double totalScore = 0;
        int count = 0;

        for(SubjectAmtoMapping m : mappings){

            Double academicScore =
                    tDetRepo.findScoreByStudentIdAndSubjectId(studentId, m.getSubject().getId());

            if(academicScore == null){
                continue;
            }

            totalScore += academicScore;
            count++;
        }

        if(count == 0){
            return null;
        }

        double result = totalScore / count;

        if(result < 70){
            return null;
        }

        return result;
    }
}


