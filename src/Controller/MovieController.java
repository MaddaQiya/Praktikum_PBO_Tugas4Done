/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import dao.MovieDAO;
import Model.Movie;
import java.util.List;

/**
 *
 * @author madda
 */


/**
 * Controller Movie (MVC)
 * Jembatan antara View dan DAO/Model
 */
public class MovieController {

    private final MovieDAO movieDAO;

    public MovieController() {
        this.movieDAO = new MovieDAO();
    }

    /**
     * Tambah data movie baru
     */
    public boolean tambahMovie(String judul, double alur, double penokohan, double akting) {
        if (judul == null || judul.trim().isEmpty()) return false;
        Movie movie = new Movie(judul.trim(), alur, penokohan, akting);
        return movieDAO.tambah(movie);
    }

    /**
     * Ambil semua data movie
     */
    public List<Movie> getAllMovie() {
        return movieDAO.getAll();
    }

    /**
     * Update data movie berdasarkan id
     */
    public boolean updateMovie(int id, String judul, double alur, double penokohan, double akting) {
        if (judul == null || judul.trim().isEmpty()) return false;
        Movie movie = new Movie(id, judul.trim(), alur, penokohan, akting);
        return movieDAO.update(movie);
    }

    /**
     * Hapus data movie berdasarkan id
     */
    public boolean deleteMovie(int id) {
        return movieDAO.delete(id);
    }
}
