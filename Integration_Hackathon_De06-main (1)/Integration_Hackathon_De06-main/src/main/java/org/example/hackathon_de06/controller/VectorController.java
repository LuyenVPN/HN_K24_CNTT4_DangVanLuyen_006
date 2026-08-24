package org.example.hackathon_de06.controller;

import org.example.hackathon_de06.service.EnrollmentService;
import org.example.hackathon_de06.service.RAGService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class VectorController {
    private final RAGService ragService;

    public VectorController(RAGService ragService) {
        this.ragService = ragService;
    }
//    @PostMapping("/vector")
//    public String vector(vectorSe String userMessage) {
//        return ragService.vector(userMessage);}
}
