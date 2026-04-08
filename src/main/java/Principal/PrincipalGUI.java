/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Principal;

/**
 *
 * @author jeron
 */

import Modelo.Curso;
import Vista.VistaEstudianteGUI;
import Controlador.ControladorEstudianteGUI;

public class PrincipalGUI {
    public static void main(String[] args) {
        Curso curso = new Curso();
        VistaEstudianteGUI vista = new VistaEstudianteGUI();
        ControladorEstudianteGUI controlador = new ControladorEstudianteGUI(curso, vista);
        vista.setVisible(true);
    }
}