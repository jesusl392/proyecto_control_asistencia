package org.example.Controlador;

import org.example.Modelo.Asistencia;
import org.example.Modelo.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class AsistenciaController {

    private List<Asistencia> asistencias = new ArrayList<>();
    private EstudianteController estudianteController;

    public AsistenciaController(EstudianteController estudianteController) {
        this.estudianteController = estudianteController;
    }

    // marcar asistencia
    // true para saber que se marco asistencia correctamente
    // false para saber que ya se habia marcado asistencia antes
    public boolean marcarAsistencia(String id, String fecha, boolean estado) {

        // validar que exista
        Estudiante e = estudianteController.buscarEstudiante(id);
        if (e == null) return false;

        // evitar duplicados
        for (Asistencia a : asistencias) {
            if (a.getIdEstudiante().equals(id) && a.getFecha().equals(fecha)) {
                return false;
            }
        }

        asistencias.add(new Asistencia(id, fecha, estado));
        return true;
    }

    // devuelve las listas de asistencia del estudiante seleccionado
    public List<Asistencia> consultarAsistencia(String id) {

        List<Asistencia> resultado = new ArrayList<>();

        for (Asistencia a : asistencias) {
            if (a.getIdEstudiante().equals(id)) {
                resultado.add(a);
            }
        }

        return resultado;
    }

    // elimina alguna asistencia del estudiante seleccionado
    public void eliminarAsistencia(String id, String fecha) {
        asistencias.removeIf(a ->
                a.getIdEstudiante().equals(id) && a.getFecha().equals(fecha)
        );
    }
}
