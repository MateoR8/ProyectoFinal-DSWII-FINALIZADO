package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> { }