package com.klu.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class CollabApplicationRequest {

    private Long studentId;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer collaborationId; 

}