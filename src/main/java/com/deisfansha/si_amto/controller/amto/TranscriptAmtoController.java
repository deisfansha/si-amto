package com.deisfansha.si_amto.controller.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.dtoRequest.BatchTranscriptAmto;
import com.deisfansha.si_amto.service.amto.TranscriptAmtoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/api/transcript_amto/")
public class TranscriptAmtoController {
    @Autowired
    private TranscriptAmtoService tas;

    @PostMapping("/batch")
    public ResponseEntity<ApiResponse> createBatch(
            @RequestBody BatchTranscriptAmto request){

        return ResponseEntity.ok(
                tas.createBatch(request)
        );
    }

    @GetMapping("/print/{id}")
    public ResponseEntity<InputStreamResource> printTranscript(
            @PathVariable Long id) throws Exception {

        ByteArrayInputStream file =
                tas.generateTranscriptAmto(id);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition",
                "attachment; filename=transcript_amto.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(file));
    }

//    @DeleteMapping("/batch")
//    public ResponseEntity<ApiResponse> deleteBatch(
//            @RequestBody BatchTranscriptAmto request){
//
//        return ResponseEntity.ok(
//                tas.delete(request)
//        );
//    }
}
