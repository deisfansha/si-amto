package com.deisfansha.si_amto.dtoResponse;

import com.deisfansha.si_amto.model.TranscriptDetail;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TranscriptDetailScore {
    private String subjectCode;
    private String nameSubject;
    private int credit;
    private Double score;
    private Double gradePoint;
    private String gradeLetter;

    public TranscriptDetailScore(TranscriptDetail td) {
        this.subjectCode = td.getSubject().getSubjectNumber();
        this.nameSubject = td.getSubject().getNameSubject();
        this.credit = td.getSubject().getCredit();
        this.score = td.getScore();
        this.gradePoint = td.getGrade_point();
        this.gradeLetter = td.getGrade_letter();
    }
}
