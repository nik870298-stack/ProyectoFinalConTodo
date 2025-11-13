package org.example.model;

public class Curso {
    private int idCurso;
    private String nombre;
    private int creditos;
    private int profesorId;

    public Curso(int idCurso, String nombre, int creditos, int profesorId) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.creditos = creditos;
        this.profesorId = profesorId;
    }


    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(int profesorId) {
        this.profesorId = profesorId;
    }


    @Override
    public String toString() {
        return "Curso{" +
                "idCurso=" + idCurso +
                ", nombre='" + nombre + '\'' +
                ", creditos=" + creditos +
                ", profesorId=" + profesorId +
                '}';
    }
}
