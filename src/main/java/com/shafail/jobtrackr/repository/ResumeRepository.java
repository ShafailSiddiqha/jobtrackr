package com.shafail.jobtrackr.repository;

import com.shafail.jobtrackr.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByCategory(String category);
}
