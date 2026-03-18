package com.deisfansha.si_amto.controller.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.MessageContains;
import com.deisfansha.si_amto.model.amto.SubjectAmto;
import com.deisfansha.si_amto.service.amto.SubjectAmtoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/subject_amto")
public class SubjectAmtoController {
    @Autowired
    private SubjectAmtoService sas;

    @GetMapping("/{active}")
    public ResponseEntity<ApiResponse<List<SubjectAmto>>> getAllSubjectAmtoByActive(@PathVariable Boolean active){
        List<SubjectAmto> sa = sas.getAllByActive(active);
        if (sa.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse<>(MessageContains.DATA_NOT_FOUND, null, true));
        }
        return ResponseEntity.ok(new ApiResponse<>(MessageContains.DATA_FOUND, sa, true));
    }

    @PostMapping
    public ResponseEntity createSubjectAmto(@RequestBody SubjectAmto request){
        ApiResponse response = sas.createSubjectAmto(request);

        if (!response.isSuccess()){
            return ResponseEntity.badRequest().body(response);
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity updateSubjectAmto(@PathVariable Long id, @RequestBody SubjectAmto request){
        ApiResponse response = sas.updatedSubjectById(id, request);

        if (!response.isSuccess()){
            return ResponseEntity.badRequest().body(response);
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity softDeleteSubjectAmto(@PathVariable Long id){
        ApiResponse response = sas.softDeleteSubjectAmtoById(id);

        if (!response.isSuccess()){
            return ResponseEntity.badRequest().body(response);
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/import")
    public ResponseEntity<ApiResponse> importSubjectAmto(@RequestParam("file") MultipartFile file){
        ApiResponse response = sas.importSubjectsAmto(file);
        return ResponseEntity.ok(response);
    }
}
