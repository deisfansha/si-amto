package com.deisfansha.si_amto.dtoRequest;

import lombok.Data;

@Data
public class SubjectAmtoPrint {
    private String subjectCode;
    private String subjectName;
    private int theory;
    private int practice;
    private Double score;
}
