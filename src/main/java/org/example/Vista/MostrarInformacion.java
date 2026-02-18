package org.example.Vista;

import org.example.Modelo.Asistencia;
import org.example.Modelo.Estudiante;

public class MostrarInformacion {
    public void verInfoEstudiante(Estudiante estudiante){
        System.out.println("Informacion estudiante:");
        System.out.println("nombres estudiante" + estudiante.getNombreEstudiante());
        System.out.println("carrera del estudiante" + estudiante.getCarrera());
        System.out.println("id del estudiante" + estudiante.getId());
    }
    public void verInfoAsistencia(Asistencia asistencia){
        System.out.println("Informacion asistencia:");
        System.out.println("ID estudiante: " + asistencia.getIdEstudiante());
        System.out.println("Fecha: " + asistencia.getFecha());
        System.out.println("Estado: " + (asistencia.isAsistencia() ? "Asistió" : "No asistió"));
    }
}
