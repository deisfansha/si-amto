package com.deisfansha.si_amto.dtoRequest;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateTranscript {
    private String code;
    private Double ipk;
    private LocalDate graduDate;
    private String tittle;
}
