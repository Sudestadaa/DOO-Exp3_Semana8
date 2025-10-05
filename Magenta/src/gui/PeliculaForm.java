
package gui;

import controller.CarteleraController;
import modelo.Pelicula;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class PeliculaForm extends JDialog {
    private JTextField txtTitulo, txtDirector, txtAnio, txtDuracion;
    private JComboBox<String> comboGenero;
    private JButton btnGuardar, btnCancelar, btnLimpiar;

    private CarteleraController controller;

    public PeliculaForm(JFrame parent) {
        super(parent, "Agregar Película", true);
        controller = new CarteleraController();

        setLayout(new BorderLayout());

        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        panelCampos.add(new JLabel("Título"));
        txtTitulo = new JTextField();
        panelCampos.add(txtTitulo);

        panelCampos.add(new JLabel("Director"));
        txtDirector = new JTextField();
        panelCampos.add(txtDirector);

        panelCampos.add(new JLabel("Año"));
        txtAnio = new JTextField();
        panelCampos.add(txtAnio);

        panelCampos.add(new JLabel("Duración (minutos)"));
        txtDuracion = new JTextField();
        panelCampos.add(txtDuracion);

        panelCampos.add(new JLabel("Género"));
        comboGenero = new JComboBox<>(new String[]{"Comedia", "Drama", "Acción", "Terror", "Ciencia Ficción", "Infantil", "Otro"});
        panelCampos.add(comboGenero);

        add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnLimpiar = new JButton("Limpiar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarPelicula());
        btnCancelar.addActionListener(e -> dispose());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        pack();
        setLocationRelativeTo(parent);
    }

    private void guardarPelicula() {
        try {
            String titulo = txtTitulo.getText().trim();
            String director = txtDirector.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int duracion = Integer.parseInt(txtDuracion.getText().trim());
            String genero = comboGenero.getSelectedItem().toString();

            Pelicula pelicula = new Pelicula(0, titulo, director, anio, duracion, genero);
            controller.insertarPelicula(pelicula);

            JOptionPane.showMessageDialog(this, "Película agregada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Año y duración deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar película: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtTitulo.setText("");
        txtDirector.setText("");
        txtAnio.setText("");
        txtDuracion.setText("");
        comboGenero.setSelectedIndex(0);
    }
}
