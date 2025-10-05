
package gui;

import controller.CarteleraController;
import modelo.Pelicula;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MainFrame extends JFrame {
    private JTable tablaPeliculas;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> comboGenero;
    private JTextField txtAnioMin, txtAnioMax;
    private CarteleraController controller;

    public MainFrame() {
        setTitle("Gestion Cartelera - Cine Magenta");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        controller = new CarteleraController();

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton btnAgregar = new JButton("Agregar Película");
        JButton btnModificar = new JButton("Modificar Película");
        JButton btnEliminar = new JButton("Eliminar Película");
        JButton btnBuscar = new JButton("Buscar Película");
        panelBotones.add(btnAgregar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);

        // Filtros
        JPanel panelFiltros = new JPanel(new FlowLayout());
        comboGenero = new JComboBox<>();
        comboGenero.addItem("(Todos)");
        comboGenero.addItem("Comedia");
        comboGenero.addItem("Drama");
        comboGenero.addItem("Acción");
        comboGenero.addItem("Terror");
        comboGenero.addItem("Ciencia Ficción");
        comboGenero.addItem("Infantil");
        comboGenero.addItem("Otro");

        txtAnioMin = new JTextField(5);
        txtAnioMax = new JTextField(5);
        JButton btnFiltrar = new JButton("Filtrar");
        JButton btnLimpiar = new JButton("Limpiar");

        panelFiltros.add(new JLabel("Género:"));
        panelFiltros.add(comboGenero);
        panelFiltros.add(new JLabel("Año min:"));
        panelFiltros.add(txtAnioMin);
        panelFiltros.add(new JLabel("Año max:"));
        panelFiltros.add(txtAnioMax);
        panelFiltros.add(btnFiltrar);
        panelFiltros.add(btnLimpiar);

        // Tabla
        String[] columnas = {"ID", "Título", "Director", "Año", "Duración", "Género"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaPeliculas = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaPeliculas);

        // Layout principal
        add(panelBotones, BorderLayout.NORTH);
        add(panelFiltros, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // Acciones botones
        btnAgregar.addActionListener(e -> {
            PeliculaForm f = new PeliculaForm(this);
            f.setVisible(true);
            cargarTodasPeliculas();
        });

        btnModificar.addActionListener(e -> {
            ModificarPeliculaForm f = new ModificarPeliculaForm(this);
            f.setVisible(true);
            cargarTodasPeliculas();
        });

        btnEliminar.addActionListener(e -> {
            EliminarPeliculaForm f = new EliminarPeliculaForm(this);
            f.setVisible(true);
            cargarTodasPeliculas();
        });

        btnBuscar.addActionListener(e -> {
            BuscarPeliculaForm f = new BuscarPeliculaForm(this);
            f.setVisible(true);
        });

        btnFiltrar.addActionListener(e -> filtrarPeliculas());

        btnLimpiar.addActionListener(e -> {
            comboGenero.setSelectedIndex(0);
            txtAnioMin.setText("");
            txtAnioMax.setText("");
            cargarTodasPeliculas();
        });

        comboGenero.addActionListener(e -> filtrarPeliculas());

        cargarTodasPeliculas();
    }

    private void cargarTodasPeliculas() {
        try {
            List<Pelicula> peliculas = controller.listarPeliculas();
            cargarPeliculasEnTabla(peliculas);
        } catch (SQLException ex) {
            mostrarError("Error al listar películas: " + ex.getMessage());
        }
    }

    private void filtrarPeliculas() {
        try {
            String genero = comboGenero.getSelectedItem().toString();
            Integer anioMin = txtAnioMin.getText().isEmpty() ? null : Integer.parseInt(txtAnioMin.getText());
            Integer anioMax = txtAnioMax.getText().isEmpty() ? null : Integer.parseInt(txtAnioMax.getText());
            List<Pelicula> peliculas = controller.filtrarPeliculas(genero.equals("(Todos)") ? null : genero, anioMin, anioMax);
            cargarPeliculasEnTabla(peliculas);
        } catch (NumberFormatException ex) {
            mostrarError("Años deben ser números válidos");
        } catch (SQLException ex) {
            mostrarError("Error al filtrar películas: " + ex.getMessage());
        }
    }

    private void cargarPeliculasEnTabla(List<Pelicula> lista) {
        modeloTabla.setRowCount(0);
        for (Pelicula p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getId(), p.getTitulo(), p.getDirector(), p.getAnio(), p.getDuracion(), p.getGenero()
            });
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
