package com.deisfansha.si_amto.dtoRequest;

import lombok.Data;

import java.util.List;

@Data
public class BatchTranscriptAmto {
    private Long licenseId;
    private List<Long> studentIds;
}
