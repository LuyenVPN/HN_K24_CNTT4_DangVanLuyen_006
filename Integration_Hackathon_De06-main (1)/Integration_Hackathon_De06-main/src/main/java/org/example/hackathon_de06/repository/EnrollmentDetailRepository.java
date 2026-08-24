package org.example.hackathon_de06.repository;

import org.example.hackathon_de06.model.entity.EnrollmentDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentDetailRepository extends JpaRepository<EnrollmentDetail, Long> {
}
