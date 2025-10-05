
package gui;

import controller.CarteleraController;
import modelo.Pelicula;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class ModificarPeliculaForm extends JDialog {
    private JTextField txtId, txtTitulo, txtDirector, txtAnio, txtDuracion;
    private JComboBox<String> comboGenero;
    private JButton btnBuscar, btnGuardar, btnCancelar, btnLimpiar;
    private CarteleraController controller;

    public ModificarPeliculaForm(JFrame parent) {
        super(parent, "Modificar Película", true);
        controller = new CarteleraController();

        setLayout(new BorderLayout());

        JPanel panelCampos = new JPanel(new GridLayout(6, 2, 10, 10));
        panelCampos.add(new JLabel("ID"));
        txtId = new JTextField();
        panelCampos.add(txtId);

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
        btnBuscar = new JButton("Buscar");
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnBuscar);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCancelar);

        add(panelBotones, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscarPelicula());
        btnGuardar.addActionListener(e -> guardarCambios());
        btnCancelar.addActionListener(e -> dispose());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        pack();
        setLocationRelativeTo(parent);
    }

    private void buscarPelicula() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Pelicula p = controller.buscarPeliculaPorId(id);
            if (p != null) {
                txtTitulo.setText(p.getTitulo());
                txtDirector.setText(p.getDirector());
                txtAnio.setText(String.valueOf(p.getAnio()));
                txtDuracion.setText(String.valueOf(p.getDuracion()));
                comboGenero.setSelectedItem(p.getGenero());
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la película con ese ID", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void guardarCambios() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String titulo = txtTitulo.getText().trim();
            String director = txtDirector.getText().trim();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int duracion = Integer.parseInt(txtDuracion.getText().trim());
            String genero = comboGenero.getSelectedItem().toString();

            Pelicula pelicula = new Pelicula(id, titulo, director, anio, duracion, genero);
            controller.modificarPelicula(pelicula);

            JOptionPane.showMessageDialog(this, "Película modificada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Año, Duración y ID deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al modificar película: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtDirector.setText("");
        txtAnio.setText("");
        txtDuracion.setText("");
        comboGenero.setSelectedIndex(0);
    }
}
