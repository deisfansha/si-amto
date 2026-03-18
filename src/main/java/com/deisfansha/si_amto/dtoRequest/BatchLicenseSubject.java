package com.deisfansha.si_amto.dtoRequest;

import lombok.Data;

import java.util.List;

@Data
public class BatchLicenseSubject {
    private List<Long> subjectIds;
}
