package org.example.model;

public class Profesor extends Persona{
    private String departamento;
    private double salario;

    public Profesor(int id, String nombre, String apellido, String correo, String departamento, double salario) {
        super(id, nombre, apellido, correo);
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "ID:" + id + "\nProfesor: " + nombre + " " + apellido +
                "\nCorreo: " + correo +
                "\nDepartamento: " + departamento +
                "\nSalario: $" + salario;
    }
}
