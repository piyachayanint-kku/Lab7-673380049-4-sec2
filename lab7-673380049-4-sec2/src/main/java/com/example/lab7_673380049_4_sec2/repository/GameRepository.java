package com.example.lab7_673380049_4_sec2.repository;

import com.example.lab7_673380049_4_sec2.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    // JpaRepository ให้ CRUD methods พื้นฐานมาแล้ว (save, findAll, findById, deleteById)
}