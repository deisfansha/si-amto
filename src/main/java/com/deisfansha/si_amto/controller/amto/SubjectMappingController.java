package com.deisfansha.si_amto.controller.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.dtoRequest.BatchCurriDet;
import com.deisfansha.si_amto.dtoRequest.BatchLicenseSubject;
import com.deisfansha.si_amto.service.amto.SubjectMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mapping")
public class SubjectMappingController {
    @Autowired
    private SubjectMappingService sms;

    @PostMapping("/batch/{id}")
    public ResponseEntity<ApiResponse> createBatch(
            @PathVariable Long id,
            @RequestBody BatchCurriDet request){

        ApiResponse response = sms.createBatchSubjectMapping(id, request);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<ApiResponse> updateActiveMapping(
            @PathVariable Long id){

        ApiResponse response = sms.updateActive(id);
        return ResponseEntity.ok(response);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> softDelete(@PathVariable Long id){
//
//        ApiResponse response = lss.deleteSubject(id);
//        return ResponseEntity.ok(response);
//    }

    @PostMapping("/subject-amto/copy-mapping")
    public ResponseEntity<ApiResponse> copyMapping(
            @RequestParam Long fromSubjectAmtoId,
            @RequestParam Long toSubjectAmtoId){

        return ResponseEntity.ok(sms.copySubjectAmto(fromSubjectAmtoId, toSubjectAmtoId)
        );
    }
}
