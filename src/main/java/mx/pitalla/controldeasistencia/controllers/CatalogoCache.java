package mx.pitalla.controldeasistencia.controllers;

import java.util.ArrayList;
import mx.pitalla.controldeasistencia.models.AlumnoModel;
import mx.pitalla.controldeasistencia.models.CarreraModel;
import mx.pitalla.controldeasistencia.models.ClaseModel;
import mx.pitalla.controldeasistencia.models.MaestroModel;
import mx.pitalla.controldeasistencia.models.MateriaModel;
import mx.pitallacontroldeasistencia.entities.Alumno;
import mx.pitallacontroldeasistencia.entities.Carrera;
import mx.pitallacontroldeasistencia.entities.Clase;
import mx.pitallacontroldeasistencia.entities.Maestro;
import mx.pitallacontroldeasistencia.entities.Materia;

/** Catalogos en memoria (ArrayList) para llenar tablas y JComboBox sin consultar a cada rato. */
public class CatalogoCache {

    private ArrayList<Carrera> carreras;
    private ArrayList<Alumno> alumnos;
    private ArrayList<Maestro> maestros;
    private ArrayList<Materia> materias;
    private ArrayList<Clase> clases;

    public ArrayList<Carrera> carreras() {
        if (carreras == null) recargarCarreras();
        return carreras;
    }

    public ArrayList<Alumno> alumnos() {
        if (alumnos == null) recargarAlumnos();
        return alumnos;
    }

    public ArrayList<Maestro> maestros() {
        if (maestros == null) recargarMaestros();
        return maestros;
    }

    public ArrayList<Materia> materias() {
        if (materias == null) recargarMaterias();
        return materias;
    }

    public ArrayList<Clase> clases() {
        if (clases == null) recargarClases();
        return clases;
    }

    public ArrayList<Carrera> recargarCarreras() {
        carreras = new ArrayList<>(new CarreraModel().listar());
        return carreras;
    }

    public ArrayList<Alumno> recargarAlumnos() {
        alumnos = new ArrayList<>(new AlumnoModel().listar());
        return alumnos;
    }

    public ArrayList<Maestro> recargarMaestros() {
        maestros = new ArrayList<>(new MaestroModel().listar());
        return maestros;
    }

    public ArrayList<Materia> recargarMaterias() {
        materias = new ArrayList<>(new MateriaModel().listar());
        return materias;
    }

    public ArrayList<Clase> recargarClases() {
        clases = new ArrayList<>(new ClaseModel().listar());
        return clases;
    }
}