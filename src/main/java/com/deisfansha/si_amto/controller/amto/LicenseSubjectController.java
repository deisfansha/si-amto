package com.deisfansha.si_amto.controller.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.dtoRequest.BatchLicenseSubject;
import com.deisfansha.si_amto.service.amto.LicenseSubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/amto/license_subject")
public class LicenseSubjectController {
    @Autowired
    private LicenseSubjectService lss;

    @PostMapping("/batch/{id}")
    public ResponseEntity<ApiResponse> createBatch(
            @PathVariable Long id,
            @RequestBody BatchLicenseSubject request){

        ApiResponse response = lss.createBatch(id, request);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<ApiResponse> updateActive(
            @PathVariable Long id,
            @RequestParam Boolean active){

        ApiResponse response = lss.updateActive(id,active);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/license-subject/copy")
    public ResponseEntity<ApiResponse> copySubject(
            @RequestParam Long fromLicenseId,
            @RequestParam Long toLicenseId){

        return ResponseEntity.ok(
                lss.copySubject(fromLicenseId, toLicenseId)
        );
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> softDelete(@PathVariable Long id){
//
//        ApiResponse response = lss.deleteSubject(id);
//        return ResponseEntity.ok(response);
//    }
}
