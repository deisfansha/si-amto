package com.deisfansha.si_amto.controller;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.MessageContains;
import com.deisfansha.si_amto.dtoRequest.ScoreBatchRequest;
import com.deisfansha.si_amto.dtoResponse.CurriculumResponse;
import com.deisfansha.si_amto.dtoResponse.TranscriptDetailScore;
import com.deisfansha.si_amto.model.TranscriptDetail;
import com.deisfansha.si_amto.service.TranscriptDetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/transcript-detail")
public class TranscriptDetController {
    @Autowired
    private TranscriptDetService transcriptDetService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<List<TranscriptDetailScore>>> getTranscriptDetailScore(@PathVariable Long id){
        List<TranscriptDetailScore> response = transcriptDetService.getTranscriptDetById(id).stream()
                .map(TranscriptDetailScore::new)
                .toList();
        if (response.isEmpty()){
            return  ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse<>(MessageContains.DATA_NOT_FOUND, null, false));}

        return ResponseEntity.ok(new ApiResponse<>(MessageContains.DATA_FOUND, response,true));
    }

    @PostMapping("/{id}")
    public ResponseEntity inputBatchScore (@PathVariable Long id, @RequestBody ScoreBatchRequest request){
        ApiResponse response = transcriptDetService.inputScoreBatch(id, request);

        if(!response.isSuccess()){
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);

    }
    @PostMapping("/import-score")
    public ResponseEntity<ApiResponse> importScore(
            @RequestParam("file") MultipartFile file,
            @RequestParam Long curriculumId){

        return ResponseEntity.ok(
                transcriptDetService.importScore(file, curriculumId)
        );
    }
}
