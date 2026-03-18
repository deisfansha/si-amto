package com.deisfansha.si_amto.dtoResponse;

import com.deisfansha.si_amto.model.Transcript;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TranscriptResponse {
    private String nameStudent;
    private String npm;
    private String nameMajor;
    private String curriculum;
    private LocalDate graduDate;
    private String transcriptNumber;
    private Double gpa;
    private String title;

    public TranscriptResponse(Transcript transcript) {
        this.nameStudent = transcript.getStudent().getName();
        this.npm = transcript.getStudent().getStudentNumber();
        this.nameMajor = transcript.getStudent().getMajor().getName();
        this.curriculum = transcript.getStudent().getCurriculum().getName();
        this.graduDate = transcript.getGradu_date();
        this.transcriptNumber = transcript.getTranscriptNumber();
        this.gpa = transcript.getGpa();
        this.title = transcript.getTitleThesis();
    }
}
