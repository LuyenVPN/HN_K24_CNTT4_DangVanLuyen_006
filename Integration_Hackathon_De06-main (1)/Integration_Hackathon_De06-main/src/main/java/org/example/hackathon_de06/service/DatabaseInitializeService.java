package org.example.hackathon_de06.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.hackathon_de06.model.entity.*;
import org.example.hackathon_de06.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DatabaseInitializeService {

    private final FieldRepository fieldRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    @PostConstruct
    public void initializeDatabase() {
        if (fieldRepository.count() == 0) {
            System.out.println("Initializing generic data for De06...");
            Field c1 = fieldRepository.save(new Field(null, "Type A", "Description A"));
            Field c2 = fieldRepository.save(new Field(null, "Type B", "Description B"));
            
            courseRepository.saveAll(List.of(
                new Course(null, "Item 1", "Desc 1", new BigDecimal("100000"), 50, null, c1),
                new Course(null, "Item 2", "Desc 2", new BigDecimal("200000"), 30, null, c2)
            ));
            
            studentRepository.saveAll(List.of(
                new Student(null, "User A", "0901234567", "a@example.com", "Address A"),
                new Student(null, "User B", "0912345678", "b@example.com", "Address B")
            ));
        }
    }
}
