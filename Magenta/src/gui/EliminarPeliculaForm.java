
package gui;

import controller.CarteleraController;
import modelo.Pelicula;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class EliminarPeliculaForm extends JDialog {
    private JTextField txtId;
    private JButton btnBuscar, btnEliminar, btnCancelar, btnLimpiar;
    private JTable tablaInfo;
    private DefaultTableModel modeloTabla;
    private CarteleraController controller;

    public EliminarPeliculaForm(JFrame parent) {
        super(parent, "Eliminar Película", true);
        controller = new CarteleraController();
        setLayout(new BorderLayout());

        JPanel panelInput = new JPanel(new FlowLayout());
        panelInput.add(new JLabel("ID Película:"));
        txtId = new JTextField(10);
        panelInput.add(txtId);

        btnBuscar = new JButton("Buscar");
        panelInput.add(btnBuscar);
        add(panelInput, BorderLayout.NORTH);

        String[] columnas = {"ID", "Título", "Director", "Año", "Duración", "Género"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaInfo = new JTable(modeloTabla);
        add(new JScrollPane(tablaInfo), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        btnCancelar = new JButton("Cancelar");
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCancelar);
        add(panelBotones, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscarPeliculaPorId());
        btnEliminar.addActionListener(e -> eliminarPelicula());
        btnCancelar.addActionListener(e -> dispose());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        pack();
        setLocationRelativeTo(parent);
    }

    private void buscarPeliculaPorId() {
        modeloTabla.setRowCount(0);
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Pelicula p = controller.buscarPeliculaPorId(id);
            if (p != null) {
                modeloTabla.addRow(new Object[]{
                    p.getId(), p.getTitulo(), p.getDirector(), p.getAnio(), p.getDuracion(), p.getGenero()
                });
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró la película con ese ID", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarPelicula() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            controller.eliminarPelicula(id);

            JOptionPane.showMessageDialog(this, "Película eliminada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        modeloTabla.setRowCount(0);
    }
}
