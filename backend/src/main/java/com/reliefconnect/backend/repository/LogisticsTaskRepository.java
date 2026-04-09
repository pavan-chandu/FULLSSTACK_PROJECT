package com.reliefconnect.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.reliefconnect.backend.entity.LogisticsTask;

public interface LogisticsTaskRepository extends JpaRepository<LogisticsTask, Long> {
}
