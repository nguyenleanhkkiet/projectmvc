package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candidate {
    private int candidateId;
    private int candidateType; // 1: Experience, 2: Fresher, 3: Intern
    private String fullName;
    private String birthDate;
    private String address;
    private String homeTown;
    private String phone;
    private String email;
}