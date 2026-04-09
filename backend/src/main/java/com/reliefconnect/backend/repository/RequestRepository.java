package com.reliefconnect.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.reliefconnect.backend.entity.Request;

public interface RequestRepository extends JpaRepository<Request, Long> {
}
