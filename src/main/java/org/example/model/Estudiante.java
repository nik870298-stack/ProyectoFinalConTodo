package org.example.model;

public class Estudiante extends Persona {
    private String programa;
    private double promedio;

    public Estudiante(int id, String nombre, String apellido, String correo, String programa , double promedio) {
        super(id, nombre, apellido, correo);
        this.programa = programa;
        this.promedio = promedio;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }


    @Override
    public String toString() {
        return "ID:" + id + "\nEstudiante: " + nombre + " " + apellido +
                "\nCorreo: " + correo +
                "\nPrograma: " + programa +
                "\nPromedio: " + promedio;
    }
}
