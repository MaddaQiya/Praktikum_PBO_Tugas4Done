/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author madda
 */
import Model.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi CRUD Movie menggunakan JDBC
 * Menerapkan konsep OOP: Inheritance (extends BaseDAO) + implements ICRUDMovie
 */
public class MovieDAO extends BaseDAO implements ICRUDMovie {

    @Override
    public boolean tambah(Movie movie) {
        String sql = "INSERT INTO movie (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, movie.getJudul());
            ps.setDouble(2, movie.getAlur());
            ps.setDouble(3, movie.getPenokohan());
            ps.setDouble(4, movie.getAkting());
            ps.setDouble(5, movie.getNilai());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error tambah movie: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Movie> getAll() {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM movie";
        try (Connection conn = getConn();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Movie m = new Movie(
                    rs.getInt("id"),
                    rs.getString("judul"),
                    rs.getDouble("alur"),
                    rs.getDouble("penokohan"),
                    rs.getDouble("akting")
                );
                list.add(m);
            }

        } catch (SQLException e) {
            System.err.println("Error getAll movie: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean update(Movie movie) {
        String sql = "UPDATE movie SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id=?";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, movie.getJudul());
            ps.setDouble(2, movie.getAlur());
            ps.setDouble(3, movie.getPenokohan());
            ps.setDouble(4, movie.getAkting());
            ps.setDouble(5, movie.getNilai());
            ps.setInt(6, movie.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error update movie: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM movie WHERE id=?";
        try (Connection conn = getConn();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error delete movie: " + e.getMessage());
            return false;
        }
    }
}
