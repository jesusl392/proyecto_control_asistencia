package org.example.Modelo;

public class Asistencia {
    private String idEstudiante;
    private String fecha;
    private boolean asistencia;

    public Asistencia() {
    }

    public Asistencia(String idEstudiante, String fecha, boolean asistencia) {
        this.idEstudiante = idEstudiante;
        this.fecha = fecha;
        this.asistencia = asistencia;
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(String idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public boolean isAsistencia() {
        return asistencia;
    }

    public void setAsistencia(boolean asistencia) {
        this.asistencia = asistencia;
    }
}
