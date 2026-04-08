/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author jeron
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import Modelo.Estudiante;

public class VistaEstudianteGUI extends JFrame {
    // Componentes
    private JTextField tfCodigo, tfNombre, tfNotaDesarrollo, tfNotaMatematica, tfLimite, tfIncremento;
    private JTextArea taSalida;
    private JButton btnRegistrar, btnMostrarOrdenados, btnMostrarMayor, btnIncrementar, btnModificar;
    
    public VistaEstudianteGUI() {
        setTitle("Gestión de Estudiantes");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel de entrada
        JPanel panelEntrada = new JPanel(new GridLayout(7, 2, 5, 5));
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Datos Estudiante"));

        tfCodigo = new JTextField();
        tfNombre = new JTextField();
        tfNotaDesarrollo = new JTextField();
        tfNotaMatematica = new JTextField();
        tfLimite = new JTextField();
        tfIncremento = new JTextField();

        panelEntrada.add(new JLabel("Código:"));
        panelEntrada.add(tfCodigo);
        panelEntrada.add(new JLabel("Nombre:"));
        panelEntrada.add(tfNombre);
        panelEntrada.add(new JLabel("Nota Desarrollo:"));
        panelEntrada.add(tfNotaDesarrollo);
        panelEntrada.add(new JLabel("Nota Matemática:"));
        panelEntrada.add(tfNotaMatematica);
        panelEntrada.add(new JLabel("Límite:"));
        panelEntrada.add(tfLimite);
        panelEntrada.add(new JLabel("Incremento:"));
        panelEntrada.add(tfIncremento);

        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(1, 5, 5, 5));
        btnRegistrar = new JButton("Registrar");
        btnMostrarOrdenados = new JButton("Mostrar Ordenados");
        btnMostrarMayor = new JButton("Mayor al Límite");
        btnIncrementar = new JButton("Incrementar");
        btnModificar = new JButton("Modificar Nota");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnMostrarOrdenados);
        panelBotones.add(btnMostrarMayor);
        panelBotones.add(btnIncrementar);
        panelBotones.add(btnModificar);

        // Panel de salida
        taSalida = new JTextArea();
        taSalida.setEditable(false);
        JScrollPane scroll = new JScrollPane(taSalida);

        add(panelEntrada, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);
    }

    // Métodos de lectura
    public int getCodigo() { return Integer.parseInt(tfCodigo.getText()); }
    public String getNombre() { return tfNombre.getText(); }
    public double getNotaDesarrollo() { return Double.parseDouble(tfNotaDesarrollo.getText()); }
    public double getNotaMatematica() { return Double.parseDouble(tfNotaMatematica.getText()); }
    public double getLimite() { return Double.parseDouble(tfLimite.getText()); }
    public double getIncremento() { return Double.parseDouble(tfIncremento.getText()); }

    // Método para mostrar mensajes
    public void mostrar(String mensaje) { taSalida.append(mensaje + "\n"); }

    // Botones para el controlador
    public void addRegistrarListener(ActionListener listener) { btnRegistrar.addActionListener(listener); }
    public void addMostrarOrdenadosListener(ActionListener listener) { btnMostrarOrdenados.addActionListener(listener); }
    public void addMostrarMayorListener(ActionListener listener) { btnMostrarMayor.addActionListener(listener); }
    public void addIncrementarListener(ActionListener listener) { btnIncrementar.addActionListener(listener); }
    public void addModificarListener(ActionListener listener) { btnModificar.addActionListener(listener); }

    // Limpiar campos
    public void limpiarCampos() {
        tfCodigo.setText("");
        tfNombre.setText("");
        tfNotaDesarrollo.setText("");
        tfNotaMatematica.setText("");
        tfLimite.setText("");
        tfIncremento.setText("");
    }
}
