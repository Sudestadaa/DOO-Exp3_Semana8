
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import modelo.Pelicula;
import db.DatabaseConnection;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

public class PeliculaDAO {

    public void insertarPelicula(Pelicula pelicula) throws SQLException {
        String sql = "INSERT INTO Cartelera (titulo, director, anio, duracion, genero) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pelicula.getTitulo());
            stmt.setString(2, pelicula.getDirector());
            stmt.setInt(3, pelicula.getAnio());
            stmt.setInt(4, pelicula.getDuracion());
            stmt.setString(5, pelicula.getGenero());
            stmt.executeUpdate();
        }
    }

    public List<Pelicula> listarPeliculas() throws SQLException {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cartelera";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Pelicula p = new Pelicula(
                    rs.getInt("id"), rs.getString("titulo"), rs.getString("director"),
                    rs.getInt("anio"), rs.getInt("duracion"), rs.getString("genero")
                );
                lista.add(p);
            }
        }
        return lista;
    }

    public Pelicula buscarPeliculaPorId(int id) throws SQLException {
        String sql = "SELECT * FROM Cartelera WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Pelicula(
                        rs.getInt("id"), rs.getString("titulo"), rs.getString("director"),
                        rs.getInt("anio"), rs.getInt("duracion"), rs.getString("genero")
                    );
                }
            }
        }
        return null;
    }

    public void actualizarPelicula(Pelicula pelicula) throws SQLException {
        String sql = "UPDATE Cartelera SET titulo=?, director=?, anio=?, duracion=?, genero=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pelicula.getTitulo());
            stmt.setString(2, pelicula.getDirector());
            stmt.setInt(3, pelicula.getAnio());
            stmt.setInt(4, pelicula.getDuracion());
            stmt.setString(5, pelicula.getGenero());
            stmt.setInt(6, pelicula.getId());
            stmt.executeUpdate();
        }
    }

    public void eliminarPelicula(int id) throws SQLException {
        String sql = "DELETE FROM Cartelera WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public List<Pelicula> buscarPorTitulo(String titulo) throws SQLException {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cartelera WHERE titulo LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + titulo + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Pelicula p = new Pelicula(
                        rs.getInt("id"), rs.getString("titulo"), rs.getString("director"),
                        rs.getInt("anio"), rs.getInt("duracion"), rs.getString("genero")
                    );
                    lista.add(p);
                }
            }
        }
        return lista;
    }

    public List<Pelicula> buscarPeliculasFiltrado(String genero, Integer anioMin, Integer anioMax) throws SQLException {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cartelera WHERE 1=1";
        if (genero != null && !genero.equals("(Todos)")) {
            sql += " AND genero = ?";
        }
        if (anioMin != null) {
            sql += " AND anio >= ?";
        }
        if (anioMax != null) {
            sql += " AND anio <= ?";
        }
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            int idx = 1;
            if (genero != null && !genero.equals("(Todos)")) {
                stmt.setString(idx++, genero);
            }
            if (anioMin != null) {
                stmt.setInt(idx++, anioMin);
            }
            if (anioMax != null) {
                stmt.setInt(idx++, anioMax);
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Pelicula p = new Pelicula(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("director"),
                        rs.getInt("anio"),
                        rs.getInt("duracion"),
                        rs.getString("genero")
                    );
                    lista.add(p);
                }
            }
        }
        return lista;
    }
}
