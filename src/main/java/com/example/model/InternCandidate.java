package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InternCandidate {
    private Candidate baseCandidate;
    private String major;
    private int semester;
    private String universityName;
    private String expectedGraduationDate;
}