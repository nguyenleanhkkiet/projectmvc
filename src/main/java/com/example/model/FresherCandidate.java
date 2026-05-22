package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FresherCandidate {
    private Candidate baseCandidate;
    private String graduationDate;
    private String graduationRank;
    private String education;
}