package com.example.miproyecto.repository;

import com.example.miproyecto.model.Curso;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CursoRepository {

    private List<Curso> listaCursos = new ArrayList<>();

    public void saveCurso(Curso curso) {
        listaCursos.add(curso);
    }

    public List<Curso> getCursos() {
        return listaCursos;
    }

    public void updateCurso(String nombre, Curso cursoActualizado) {
        for (Curso c : listaCursos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                c.setDuracionMeses(cursoActualizado.getDuracionMeses());
                c.setProfesor(cursoActualizado.getProfesor());
            }
        }
    }

    public void deleteCurso(String nombre) {
        listaCursos.removeIf(curso -> curso.getNombre().equalsIgnoreCase(nombre));
    }
}