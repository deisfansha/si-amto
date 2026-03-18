package com.deisfansha.si_amto.controller.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.dtoRequest.BatchTranscriptAmto;
import com.deisfansha.si_amto.service.amto.TranscriptAmtoDetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/api/transcript_amto/detail")
public class TranscriptAmtoDetController {
    @Autowired
    private TranscriptAmtoDetService taDetService;

    @PostMapping("/batch/{transcriptId}")
    public ResponseEntity<ApiResponse> createBatchDetailAmto(
            @PathVariable Long transcriptId){

        return ResponseEntity.ok(
                taDetService.createTranscriptDetail(transcriptId)
        );
    }


}
