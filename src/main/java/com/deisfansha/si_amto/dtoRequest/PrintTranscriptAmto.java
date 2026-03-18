package com.deisfansha.si_amto.dtoRequest;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PrintTranscriptAmto {
    private String nameStudent;
    private String studentNumber;
    private String place;
    private LocalDate birthDate;
    private String address;
    private String license;

    private List<SubjectAmtoPrint> subjects;
}
