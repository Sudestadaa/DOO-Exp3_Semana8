
package gui;

import controller.CarteleraController;
import modelo.Pelicula;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class BuscarPeliculaForm extends JDialog {
    private JTextField txtId, txtTitulo;
    private JButton btnBuscar, btnCerrar;
    private JTable tablaResultados;
    private DefaultTableModel modeloTabla;
    private CarteleraController controller;

    public BuscarPeliculaForm(JFrame parent) {
        super(parent, "Buscar Película", true);
        controller = new CarteleraController();
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(new JLabel("ID Película:"));
        txtId = new JTextField(5);
        panel.add(txtId);

        panel.add(new JLabel("o Título:"));
        txtTitulo = new JTextField(15);
        panel.add(txtTitulo);

        btnBuscar = new JButton("Buscar");
        btnCerrar = new JButton("Cerrar");
        panel.add(btnBuscar);
        panel.add(btnCerrar);

        add(panel, BorderLayout.NORTH);

        String[] columnas = {"ID", "Título", "Director", "Año", "Duración", "Género"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaResultados = new JTable(modeloTabla);
        add(new JScrollPane(tablaResultados), BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscarPeliculas());
        btnCerrar.addActionListener(e -> dispose());

        pack();
        setLocationRelativeTo(parent);
    }

    private void buscarPeliculas() {
        modeloTabla.setRowCount(0);
        try {
            if (!txtId.getText().trim().isEmpty()) {
                int id = Integer.parseInt(txtId.getText().trim());
                Pelicula pelicula = controller.buscarPeliculaPorId(id);
                if (pelicula != null) {
                    modeloTabla.addRow(new Object[]{
                        pelicula.getId(),
                        pelicula.getTitulo(),
                        pelicula.getDirector(),
                        pelicula.getAnio(),
                        pelicula.getDuracion(),
                        pelicula.getGenero()
                    });
                } else {
                    JOptionPane.showMessageDialog(this, "No se encontró la película con ese ID", "Información", JOptionPane.INFORMATION_MESSAGE);
                }
            } else if (!txtTitulo.getText().trim().isEmpty()) {
                String titulo = txtTitulo.getText().trim();
                List<Pelicula> peliculas = controller.buscarPeliculasPorTitulo(titulo);
                if (peliculas.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "No se encontraron películas con ese título", "Información", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    for (Pelicula p : peliculas) {
                        modeloTabla.addRow(new Object[]{
                            p.getId(),
                            p.getTitulo(),
                            p.getDirector(),
                            p.getAnio(),
                            p.getDuracion(),
                            p.getGenero()
                        });
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Por favor ingrese ID o Título para buscar", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error en base de datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
