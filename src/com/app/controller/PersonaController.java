package com.app.controller;

import com.app.model.Persona;
import com.app.model.PersonaDAO;
import com.app.view.PersonaView;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PersonaController implements ActionListener {

    private final PersonaView vista;
    private final PersonaDAO modelo;

    // El Controlador recibe la Vista y el Modelo para operar con ellos
    public PersonaController(PersonaView vista, PersonaDAO modelo) {
        this.vista = vista;
        this.modelo = modelo;

        // Registrar el controlador como oyente de eventos del botón en la Vista
        this.vista.btnGuardar.addActionListener(this);
    }

    public void iniciar() {
        // Configuración inicial de la vista y hacerla visible
        vista.setLocationRelativeTo(null); // Centrar la ventana
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Verifica si la acción proviene del botón "Guardar"
        if (e.getSource() == vista.btnGuardar) {

            // 1. OBTENER DATOS de la Vista
            String nombre = vista.getNombreInput();
            String curp = vista.getCurpInput();
            String primer_apellido=vista.getPrimerApellidoInput();
            String segundo_apellido= vista.getSegundoApellidoInput();

            if (nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "El nombre es obligatorio.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2. CREAR Entidad (MODELO) con los datos
            Persona persona = new Persona();
            persona.setNombre(nombre);
            persona.setPrimerapellido(curp);
            persona.setPrimerapellido(primer_apellido);
            persona.setSegundoapellido(segundo_apellido);

            // 3. LLAMAR al DAO (Modelo) para la persistencia
            boolean guardadoExitoso = modelo.guardar(persona);

            // 4. ACTUALIZAR la Vista con el resultado
            if (guardadoExitoso) {
                JOptionPane.showMessageDialog(vista, "¡Persona guardada exitosamente!");
                vista.limpiarFormulario(); // Limpiar después del éxito
            } else {
                JOptionPane.showMessageDialog(vista, "Error al guardar la persona.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
