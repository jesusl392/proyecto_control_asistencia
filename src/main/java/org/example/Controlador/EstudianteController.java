package org.example.Controlador;

import org.example.Modelo.Estudiante;
import java.util.ArrayList;
import java.util.List;

public class EstudianteController {

    private List<Estudiante> estudiantes = new ArrayList<>();

    // registro
    // boolean para saber si la operacion salio bien o no
    // true para saber que se registro
    // false para saber que esta repetido
    public boolean registrarEstudiante(String id, String nombre, String carrera) {

        // evitar IDs duplicados
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                return false;
            }
        }

        estudiantes.add(new Estudiante(id, nombre, carrera));
        return true;
    }

    // buscar dentro de las listas
    public Estudiante buscarEstudiante(String id) {

        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                return e;
            }
        }

        return null;
    }

    // eliminar
    public boolean eliminarEstudiante(String id) {
        return estudiantes.removeIf(e -> e.getId().equals(id));
    }

    // listar
    public List<Estudiante> listarEstudiantes() {
        return estudiantes;
    }
}
