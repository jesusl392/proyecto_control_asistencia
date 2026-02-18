package org.example;

import org.example.Controlador.EstudianteController;
import org.example.Controlador.AsistenciaController;
import org.example.Modelo.Asistencia;
import org.example.Modelo.Estudiante;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // ===== controllers =====
        EstudianteController estudianteController = new EstudianteController();
        AsistenciaController asistenciaController = new AsistenciaController(estudianteController);


        // registrar estudiantes
        estudianteController.registrarEstudiante("001", "Juan", "Ingeniería");
        estudianteController.registrarEstudiante("002", "Ana", "Medicina");


        //listar estudiantes
        System.out.println("estudiantes: ");

        for (Estudiante e : estudianteController.listarEstudiantes()) {
            System.out.println(e);
        }


        // marcar asistencia
        asistenciaController.marcarAsistencia("001", "2026-02-18", true);
        asistenciaController.marcarAsistencia("001", "2026-02-19", false);
        asistenciaController.marcarAsistencia("002", "2026-02-18", true);


        // consultar asistencia
        System.out.println("\n---asistencias de juan---");

        List<Asistencia> lista = asistenciaController.consultarAsistencia("001");

        for (Asistencia a : lista) {
            System.out.println(
                    "Fecha: " + a.getFecha() +
                            " | Asistió: " + a.isAsistencia()
            );
        }


        // eliminar registro
        asistenciaController.eliminarAsistencia("001", "2026-02-19");

        System.out.println("\n--- despues de eliminar---");

        for (Asistencia a : asistenciaController.consultarAsistencia("001")) {
            System.out.println(
                    "Fecha: " + a.getFecha() +
                            " | Asistió: " + a.isAsistencia()
            );
        }
    }
}
