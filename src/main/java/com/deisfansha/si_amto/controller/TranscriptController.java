package com.deisfansha.si_amto.controller;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.dtoRequest.TranscriptRequest;
import com.deisfansha.si_amto.dtoRequest.UpdateTranscript;
import com.deisfansha.si_amto.model.Curriculum;
import com.deisfansha.si_amto.model.Student;
import com.deisfansha.si_amto.repository.CurriculumRepository;
import com.deisfansha.si_amto.service.TranscriptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("api/transcript")
public class TranscriptController {
    @Autowired
    TranscriptService transcriptService;
    @Autowired
    CurriculumRepository curriculumRepo;


    @GetMapping("/export/template/{curriculumId}")
    public ResponseEntity<InputStreamResource> exportTemplate(
            @PathVariable Long curriculumId) throws Exception {

        Curriculum curriculum = curriculumRepo.findById(curriculumId)
                .orElseThrow(() -> new RuntimeException("Curriculum not found"));

        ByteArrayInputStream file =
                transcriptService.exportTemplateInputScore(curriculumId);

        String filename = "template_input_score_" +
                curriculum.getName().replace(" ", "_") +
                ".xlsx";

        HttpHeaders headers = new HttpHeaders();

        headers.add("Content-Disposition",
                "attachment; filename=" + filename);

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(file));
    }

    @PostMapping
    public ResponseEntity createHeader(@RequestBody TranscriptRequest request){
        ApiResponse response = transcriptService.addHeaderTranscript(request);

        if (!response.isSuccess()){
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateHeaderTranscript(@PathVariable Long id, @RequestBody UpdateTranscript updated){
        ApiResponse response = transcriptService.updateHeader(id, updated);

        if (!response.isSuccess()){
            return ResponseEntity.status(404).body(response);
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/print")
    public ResponseEntity<byte[]> downloadTranscriptExcel(
            @PathVariable Long id) throws Exception {

        ByteArrayInputStream bis = transcriptService.generateTranscript(id);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=transcript.xlsx");
        headers.add("Content-Type",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        return ResponseEntity
                .ok()
                .headers(headers)
                .body(bis.readAllBytes());
    }

}
