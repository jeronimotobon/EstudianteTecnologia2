/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author jeron
 */

import Modelo.Curso;
import Modelo.Estudiante;
import Vista.VistaEstudianteGUI;
import java.awt.event.*;

public class ControladorEstudianteGUI {
    private Curso curso;
    private VistaEstudianteGUI vista;

    public ControladorEstudianteGUI(Curso curso, VistaEstudianteGUI vista) {
        this.curso = curso;
        this.vista = vista;
        initController();
    }

    private void initController() {
        vista.addRegistrarListener(e -> registrar());
        vista.addMostrarOrdenadosListener(e -> mostrarOrdenados());
        vista.addMostrarMayorListener(e -> mostrarMayorAlLimite());
        vista.addIncrementarListener(e -> incrementar());
        vista.addModificarListener(e -> modificarNota());
    }

    private void registrar() {
        try {
            int codigo = vista.getCodigo();
            String nombre = vista.getNombre();
            double nd = vista.getNotaDesarrollo();
            double nm = vista.getNotaMatematica();
            if (codigo > 21000) {
                curso.agregarEstudiante(new Estudiante(codigo, nombre, nd, nm));
                vista.mostrar("Estudiante registrado: " + nombre);
            } else {
                vista.mostrar("Código debe ser mayor a 21000");
            }
            vista.limpiarCampos();
        } catch (Exception ex) {
            vista.mostrar("Error en los datos: " + ex.getMessage());
        }
    }

    private void mostrarOrdenados() {
        curso.ordenarPorDefinitiva();
        for (Estudiante e : curso.getLista()) {
            vista.mostrar(e.toString());
        }
    }

    private void mostrarMayorAlLimite() {
        double limite = vista.getLimite();
        for (Estudiante e : curso.getLista()) {
            if (e.calcularDefinitiva() > limite) {
                vista.mostrar(e.toString());
            }
        }
    }

    private void incrementar() {
        double inc = vista.getIncremento();
        if (inc > 0.5) {
            vista.mostrar("Incremento máximo permitido: 0.5");
            return;
        }
        curso.incrementarDesarrollo(inc);
        vista.mostrar("Incremento aplicado a todos los estudiantes");
    }

    private void modificarNota() {
        try {
            int cod = vista.getCodigo();
            double nueva = vista.getNotaDesarrollo();
            Estudiante e = curso.buscarPorCodigo(cod);
            if (e != null) {
                e.setNotaDesarrollo(nueva);
                vista.mostrar("Nota modificada de " + e.getNombre());
            } else {
                vista.mostrar("Estudiante no encontrado");
            }
        } catch (Exception ex) {
            vista.mostrar("Error en los datos: " + ex.getMessage());
        }
    }
}
