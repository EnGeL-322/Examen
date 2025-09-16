package org.example.mscursoservice.service.impl;


import org.example.mscursoservice.entity.Curso;
import org.example.mscursoservice.repository.CursoRepository;
import org.example.mscursoservice.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoServiceImpl implements CursoService {
    @Autowired
    private CursoRepository categoriaRepository;

    @Override
    public List<Curso> listar() {
        return categoriaRepository.findAll();
    }

    @Override
    public Optional<Curso> buscar(Integer id) {
        return categoriaRepository.findById(id);
    }

    @Override
    public Curso guardar(Curso Curso) {
        return categoriaRepository.save(Curso);
    }

    @Override
    public Curso actualizar(Integer id, Curso Curso) {
        Curso.setId(id);
        return categoriaRepository.save(Curso);
    }

    @Override
    public void eliminar(Integer id) {
        categoriaRepository.deleteById(id);
    }
}
