package org.example.Modelo;

public class Estudiante {
    private String nombreEstudiante;
    private String id;
    private String carrera;

    public Estudiante() {
    }

    public Estudiante(String id, String nombreEstudiante, String carrera) {
        this.id = id;
        this.nombreEstudiante = nombreEstudiante;
        this.carrera = carrera;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombreEstudiante='" + nombreEstudiante + '\'' +
                ", id=" + id +
                ", carrera='" + carrera + '\'' +
                '}';
    }
}
