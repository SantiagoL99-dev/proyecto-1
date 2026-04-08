package com.example.miproyecto.repository;

import com.example.miproyecto.model.Estudiante;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EstudianteRepository {

    private List<Estudiante> listaStudent = new ArrayList<>();

    public void saveStudent(Estudiante estudiante) {
        listaStudent.add(estudiante);
    }

    public List<Estudiante> getStudents() {
        return listaStudent;
    }

    public void eliminar(String nombre) {
        listaStudent.removeIf(estudiante -> estudiante.getNombre().equals(nombre));
    }

    public Estudiante buscarPorId(Integer id) { // ✅ nombre mejorado
        for (Estudiante e : listaStudent) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }
}