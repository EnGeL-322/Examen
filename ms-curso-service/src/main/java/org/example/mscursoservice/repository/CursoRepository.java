package org.example.mscursoservice.repository;

import org.example.mscursoservice.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Integer> {
}
