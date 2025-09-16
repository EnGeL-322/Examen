package org.example.mscursoservice.service;


import org.example.mscursoservice.entity.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoService {
    List<Curso> listar();

    Optional<Curso> buscar(Integer id);

    Curso guardar(Curso categoria);

    Curso actualizar(Integer id, Curso categoria);

    void eliminar(Integer id);
}
