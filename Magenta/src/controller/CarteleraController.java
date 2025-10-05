
package controller;

import dao.PeliculaDAO;
import modelo.Pelicula;

import java.sql.SQLException;
import java.util.List;


public class CarteleraController {
    private PeliculaDAO peliculaDAO;

    public CarteleraController() {
        peliculaDAO = new PeliculaDAO();
    }

    public List<Pelicula> listarPeliculas() throws SQLException {
        return peliculaDAO.listarPeliculas();
    }

    public void insertarPelicula(Pelicula p) throws SQLException {
        peliculaDAO.insertarPelicula(p);
    }

    public void modificarPelicula(Pelicula p) throws SQLException {
        peliculaDAO.actualizarPelicula(p);
    }

    public void eliminarPelicula(int id) throws SQLException {
        peliculaDAO.eliminarPelicula(id);
    }

    public Pelicula buscarPeliculaPorId(int id) throws SQLException {
        return peliculaDAO.buscarPeliculaPorId(id);
    }

    public List<Pelicula> buscarPeliculasPorTitulo(String titulo) throws SQLException {
        return peliculaDAO.buscarPorTitulo(titulo);
    }

    public List<Pelicula> filtrarPeliculas(String genero, Integer anioMin, Integer anioMax) throws SQLException {
        return peliculaDAO.buscarPeliculasFiltrado(genero, anioMin, anioMax);
    }
}
