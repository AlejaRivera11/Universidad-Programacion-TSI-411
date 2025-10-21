package com.uniajc.mvc.config;

import com.uniajc.mvc.modelo.Curso;
import com.uniajc.mvc.modelo.Estudiante;
import com.uniajc.mvc.modelo.Profesor;

public class AppServices {

    private static final Estudiante ESTUDIANTE = new Estudiante();
    private static final Profesor PROFESOR = new Profesor();
    private static final Curso CURSO = new Curso();

    public static Estudiante getEstudiante() {
        return ESTUDIANTE;
    }
    public static Profesor getProfesor() {
        return PROFESOR;
    }
    public static Curso getCurso() {
        return CURSO;
    }
}




