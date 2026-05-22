package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceCandidate {
    private Candidate baseCandidate;
    private double expInYear;
    private String proSkill;
    private String lastHighestVocation;
}