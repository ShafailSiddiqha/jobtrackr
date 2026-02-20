package com.shafail.jobtrackr.repository;

import com.shafail.jobtrackr.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findAllByOrderByCompanyNameAsc();
}