package org.example.model;

import java.time.LocalDate;

public class Matricula {
    private int matriculaID;
    private int estudianteID;
    private int cursoID;
    private double notaFinal;

    public Matricula(int matriculaID, int estudianteID, int cursoID, double notaFinal) {
        this.matriculaID = matriculaID;
        this.estudianteID = estudianteID;
        this.cursoID = cursoID;
        this.notaFinal = notaFinal;
    }

    public int getMatriculaID() {
        return matriculaID;
    }

    public void setMatriculaID(int matriculaID) {
        this.matriculaID = matriculaID;
    }

    public int getEstudianteID() {
        return estudianteID;
    }

    public void setEstudianteID(int estudianteID) {
        this.estudianteID = estudianteID;
    }

    public int getCursoID() {
        return cursoID;
    }

    public void setCursoID(int cursoID) {
        this.cursoID = cursoID;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }

    @Override
    public String toString() {
        return "Matricula{" +
                "matriculaID=" + matriculaID +
                ", estudianteID=" + estudianteID +
                ", cursoID=" + cursoID +
                ", notaFinal=" + notaFinal +
                '}';
    }
}
