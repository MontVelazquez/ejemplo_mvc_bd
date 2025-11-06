package com.app.view;

import javax.swing.*;
import java.awt.FlowLayout;

public class PersonaView extends JFrame {

    public JTextField txtCurp;
    public JTextField txtNombre;
    public JTextField txtPrimerApellido;
    public JTextField txtSegundoApellido;
    public JButton btnGuardar;

    public PersonaView() {
        setTitle("Formulario de Persona - MVC");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout()); // Layout simple para el ejemplo

        // Inicialización de componentes
        txtCurp = new JTextField(20);
        txtNombre = new JTextField(20);
        txtPrimerApellido = new JTextField(20);
        txtSegundoApellido = new JTextField(20);
        btnGuardar = new JButton("Guardar Persona");

        // Añadir etiquetas y campos al frame
        add(new JLabel("Curp:"));
        add(txtCurp);
        add(new JLabel("Nombre:"));
        add(txtNombre);
        add(new JLabel("A. Paterno:"));
        add(txtPrimerApellido);
        add(new JLabel("A. Materno:"));
        add(txtSegundoApellido);
        add(btnGuardar);
    }

    // Métodos para que el Controller obtenga los datos del formulario
    public String getNombreInput() {
        return txtNombre.getText();
    }

    public String getCurpInput() {
        return txtCurp.getText();
    }

    public String getPrimerApellidoInput() {
        return txtPrimerApellido.getText();
    }

    public String getSegundoApellidoInput() {
        return txtSegundoApellido.getText();
    }

    // Método para limpiar el formulario después de guardar
    public void limpiarFormulario() {
        txtNombre.setText("");
        txtCurp.setText("");
        txtPrimerApellido.setText("");
        txtSegundoApellido.setText("");
    }
}
