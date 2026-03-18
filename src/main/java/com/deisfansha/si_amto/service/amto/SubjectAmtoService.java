package com.deisfansha.si_amto.service.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.MessageContains;
import com.deisfansha.si_amto.dtoResponse.ImportResult;
import com.deisfansha.si_amto.model.Major;
import com.deisfansha.si_amto.model.Subject;
import com.deisfansha.si_amto.model.amto.License;
import com.deisfansha.si_amto.model.amto.SubjectAmto;
import com.deisfansha.si_amto.repository.amto.SubjectAmtoRepository;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SubjectAmtoService {
    @Autowired
    private SubjectAmtoRepository subjectAmtoRepo;

    public List<SubjectAmto> getAllByActive(Boolean active){
        return  subjectAmtoRepo.findByActive(active);
    }

    public ApiResponse createSubjectAmto(SubjectAmto request){
        Optional<SubjectAmto> sa = subjectAmtoRepo.findBySubjectCode(request.getSubjectCode());
        
        if (request.getSubjectCode() == null || request.getSubjectCode().trim().isEmpty()) {
            return new ApiResponse<>(MessageContains.DATA_REQUIRED, null, false);
        }

        if (request.getName() == null || request.getName().trim().isEmpty()) {
            return new ApiResponse<>(MessageContains.DATA_REQUIRED, null, false);
        }

        if (request.getTheory() == 0) {
            return new ApiResponse<>(MessageContains.DATA_REQUIRED, null, false);
        }

        if (request.getPractice() == 0) {
            return new ApiResponse<>(MessageContains.DATA_REQUIRED, null, false);
        }

        if(sa.isPresent()){
            return new ApiResponse<>(MessageContains.DATA_ALREADY_USED, null, false);
        }

        request.setActive(true);
        SubjectAmto list = subjectAmtoRepo.save(request);
        return new ApiResponse<>(MessageContains.DATA_SUCCESSFULLY_SAVED, list, true);

    }

    public ApiResponse updatedSubjectById(Long id, SubjectAmto request) {
        return subjectAmtoRepo.findById(id).map(existingSubjectAmto -> {
            // Update field yang ingin diubah

            existingSubjectAmto.setSubjectCode(request.getSubjectCode());
            existingSubjectAmto.setName(request.getName());
            existingSubjectAmto.setTheory(request.getTheory());
            existingSubjectAmto.setPractice(request.getPractice());

            Optional<SubjectAmto> sa = subjectAmtoRepo.findBySubjectCode(request.getSubjectCode());

            if(sa.isPresent() && !sa.equals(request.getSubjectCode())){
                return new ApiResponse<>(MessageContains.DATA_ALREADY_USED, null, false);
            }

            // Simpan perubahan
            subjectAmtoRepo.save(existingSubjectAmto);

            // Kembalikan response sukses
            return new ApiResponse(MessageContains.DATA_UPDATED, existingSubjectAmto, true);

        }).orElseGet(() ->
                // Kalau data tidak ditemukan
                new ApiResponse(MessageContains.DATA_NOT_FOUND, null, false)
        );

    }
    public ApiResponse softDeleteSubjectAmtoById(Long id) {
        return subjectAmtoRepo.findById(id).map(existingSubjectAmto -> {
            // Update field yang ingin diubah
            existingSubjectAmto.setActive(false);
            // Simpan perubahan
            subjectAmtoRepo.save(existingSubjectAmto);

            // Kembalikan response sukses
            return new ApiResponse(MessageContains.DATA_DELETED, existingSubjectAmto, true);

        }).orElseGet(() ->
                // Kalau data tidak ditemukan
                new ApiResponse(MessageContains.DATA_NOT_FOUND, null, false)
        );

    }

    public ApiResponse importSubjectsAmto (MultipartFile file){
        int success = 0;
        int failed = 0;

        List<String> failedNumber = new ArrayList<>();

        try {

            String fileName = file.getOriginalFilename();

            if (fileName == null ||
                    !(fileName.endsWith(".xlsx") || fileName.endsWith(".xls"))) {

                return new ApiResponse("Unsupported file format", null, false);
            }

            Workbook workbook = new XSSFWorkbook(file.getInputStream());
            Sheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                String code = formatter.formatCellValue(row.getCell(1)).trim();
                String name = formatter.formatCellValue(row.getCell(2)).trim();
                int theory = Integer.parseInt(formatter.formatCellValue(row.getCell(3)).trim());
                int practice = Integer.parseInt(formatter.formatCellValue(row.getCell(4)).trim());

                if (code.isEmpty()) continue;

                // cek duplicate
                if (subjectAmtoRepo.existsBySubjectCode(code)) {
                    failed++;
                    failedNumber.add(code + " (Duplicate)");
                    continue;
                }

                SubjectAmto subject = new SubjectAmto();
                subject.setSubjectCode(code);
                subject.setName(name);
                subject.setTheory(theory);
                subject.setPractice(practice);
                subject.setActive(true);

                subjectAmtoRepo.save(subject);

                success++;
            }

            workbook.close();

        } catch (Exception e) {
            return new ApiResponse("Import failed: " + e.getMessage(), null, false);
        }

        ImportResult result = new ImportResult();
        result.setSuccessCount(success);
        result.setFailedCount(failed);
        result.setFailedData(failedNumber);

        return new ApiResponse("Import finished", result, true);
    }

}
