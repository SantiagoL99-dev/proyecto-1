package com.example.miproyecto.service;

import com.example.miproyecto.model.Curso;
import com.example.miproyecto.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public void save(Curso curso) {
        repository.saveCurso(curso);
    }

    public List<Curso> getCursos() { // ✅ corregido
        return repository.getCursos();
    }

    public void update(String nombre, Curso curso) {
        repository.updateCurso(nombre, curso);
    }

    public void delete(String nombre) {
        repository.deleteCurso(nombre);
    }
}