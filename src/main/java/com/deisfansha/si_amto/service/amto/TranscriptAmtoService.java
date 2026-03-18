package com.deisfansha.si_amto.service.amto;

import com.deisfansha.si_amto.ApiResponse;
import com.deisfansha.si_amto.dtoRequest.BatchTranscriptAmto;
import com.deisfansha.si_amto.dtoRequest.PrintTranscriptAmto;
import com.deisfansha.si_amto.dtoRequest.SubjectAmtoPrint;
import com.deisfansha.si_amto.model.Student;
import com.deisfansha.si_amto.model.amto.License;
import com.deisfansha.si_amto.model.amto.TranscriptAmto;
import com.deisfansha.si_amto.model.amto.TranscriptAmtoDetail;
import com.deisfansha.si_amto.repository.StudentRepository;
import com.deisfansha.si_amto.repository.amto.LicenseRepository;
import com.deisfansha.si_amto.repository.amto.TranscriptAmtoDetRepository;
import com.deisfansha.si_amto.repository.amto.TranscriptAmtoRepository;
import jakarta.transaction.Transactional;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class TranscriptAmtoService {
    @Autowired
    private TranscriptAmtoRepository taRepo;
    @Autowired
    private LicenseRepository lRepo;
    @Autowired
    private StudentRepository sRepo;
    @Autowired
    private TranscriptAmtoDetRepository transcriptAmtoDetRepo;

    @Transactional
    public ApiResponse createBatch(BatchTranscriptAmto request){

        License license = lRepo.findById(request.getLicenseId())
                .orElseThrow(() -> new RuntimeException("License not found"));

        List<TranscriptAmto> list = new ArrayList<>();

        for(Long studentId : request.getStudentIds()){

            Student student = sRepo.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Student not found"));

            boolean exists =
                    taRepo.existsByStudentIdAndLicenseId(studentId, license.getId());

            if(exists){
                continue;
            }

            TranscriptAmto entity = new TranscriptAmto();
            entity.setStudent(student);
            entity.setLicense(license);
            entity.setCreatedDate(LocalDate.now());
            entity.setActive(true);

            list.add(entity);
        }

        taRepo.saveAll(list);

        return new ApiResponse(
                "Transcript AMTO created successfully",
                list,
                true
        );
    }

    public ByteArrayInputStream generateTranscriptAmto(Long transcriptId) throws Exception {

        PrintTranscriptAmto data = buildTranscriptData(transcriptId);

        ClassPathResource resource =
                new ClassPathResource("templates/template_amto.xlsx");

        Workbook workbook = new XSSFWorkbook(resource.getInputStream());
        Sheet sheet = workbook.getSheetAt(0);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        // ======================
        // HEADER
        // ======================

        setCellValue(sheet, 9, 2, data.getNameStudent());     // C10
        setCellValue(sheet, 10, 2, data.getStudentNumber());  // C11
        setCellValue(sheet, 11, 2, data.getPlace() +", " +data.getBirthDate());               // C12
        setCellValue(sheet, 12, 2, data.getAddress());        // C13
        setCellValue(sheet, 13, 2, data.getLicense());        // C14

        // ======================
        // LOOP SUBJECT AMTO
        // ======================

        int startRow = 20; // baris 21 excel
        int no = 1;

        double totalTheory = 0;
        double totalPractice = 0;
        double totalScore = 0;

        Row templateRow = sheet.getRow(startRow);

        for (SubjectAmtoPrint s : data.getSubjects()) {

            Row row;

            if (no == 1) {
                row = templateRow;
            } else {
                sheet.shiftRows(startRow + no - 1,
                        sheet.getLastRowNum(),
                        1);

                row = sheet.createRow(startRow + no - 1);

                for (int i = 0; i < templateRow.getLastCellNum(); i++) {

                    Cell templateCell = templateRow.getCell(i);
                    Cell newCell = row.createCell(i);

                    if (templateCell != null) {
                        newCell.setCellStyle(templateCell.getCellStyle());
                    }
                }
            }

            // A21
            row.getCell(0).setCellValue(no);

            // B21
            row.getCell(1).setCellValue(
                    s.getSubjectCode() + " - " + s.getSubjectName()
            );

            // C21
            row.getCell(2).setCellValue(s.getTheory());

            // D21
            row.getCell(3).setCellValue(s.getPractice());

            // E21
            row.getCell(4).setCellValue(s.getScore().intValue());

            totalTheory += s.getTheory();
            totalPractice += s.getPractice();
            totalScore += s.getScore();

            no++;
        }

        // ======================
        // TOTAL ROW
        // ======================

        int totalRowIndex = startRow + data.getSubjects().size();

        Row totalRow = sheet.createRow(totalRowIndex);

        CellStyle style = templateRow.getCell(2).getCellStyle();

        Cell theoryCell = totalRow.createCell(2);
        theoryCell.setCellStyle(style);
        theoryCell.setCellValue(totalTheory);

        Cell practiceCell = totalRow.createCell(3);
        practiceCell.setCellStyle(style);
        practiceCell.setCellValue(totalPractice);

        Cell averageCell = totalRow.createCell(4);
        averageCell.setCellStyle(style);
        averageCell.setCellValue(
                totalScore / data.getSubjects().size()
        );

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());
    }
    private void setCellValue(Sheet sheet, int rowIndex, int colIndex, String value){

        Row row = sheet.getRow(rowIndex);

        if(row == null){
            row = sheet.createRow(rowIndex);
        }

        Cell cell = row.getCell(colIndex);

        if(cell == null){
            cell = row.createCell(colIndex);
        }

        cell.setCellValue(value);
    }
    private PrintTranscriptAmto buildTranscriptData(Long transcriptId){

        TranscriptAmto transcript = taRepo.findById(transcriptId)
                .orElseThrow(() -> new RuntimeException("Transcript not found"));

        Student student = transcript.getStudent();

        List<TranscriptAmtoDetail> details =
                transcriptAmtoDetRepo.findByTranscriptAmtoId(transcriptId);

        PrintTranscriptAmto dto = new PrintTranscriptAmto();

        dto.setNameStudent(student.getName());
        dto.setStudentNumber(student.getStudentNumber());
        dto.setPlace(student.getBirthplace());
        dto.setBirthDate(student.getBirthDate());
        dto.setAddress(student.getBatch());
        dto.setLicense(transcript.getLicense().getLicenseCode());

        List<SubjectAmtoPrint> subjects = new ArrayList<>();

        for(TranscriptAmtoDetail d : details){

            SubjectAmtoPrint s = new SubjectAmtoPrint();

            s.setSubjectCode(d.getSubjectAmto().getSubjectCode());
            s.setSubjectName(d.getSubjectAmto().getName());

            // contoh jika theory & practice dipisah
            s.setTheory(d.getSubjectAmto().getTheory());
            s.setPractice(d.getSubjectAmto().getPractice());

            s.setScore(d.getScore());

            subjects.add(s);
        }

        dto.setSubjects(subjects);

        return dto;
    }

//    @Transactional
//    public ApiResponse deleteTranscript(Long id){
//
//        TranscriptAmto transcript = taRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Transcript not found"));
//
//        boolean used = transcriptDetailRepo.existsByTranscriptAmtoId(id);
//
//        if(used){
//            return new ApiResponse(
//                    "Transcript already has detail, cannot delete",
//                    null,
//                    false
//            );
//        }
//
//        taRepo.delete(transcript);
//
//        return new ApiResponse(
//                "Transcript deleted successfully",
//                null,
//                true
//        );
//    }
}
