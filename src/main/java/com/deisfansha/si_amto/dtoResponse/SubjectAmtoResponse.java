package com.deisfansha.si_amto.dtoResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubjectAmtoResponse {
    private String amtoCode;
    private String name;
    private int durationTheory;
    private int durationPractice;
}
