/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

/**
 *
 * @author madda
 */
import Model.Movie;
import java.util.List;

/**
 * Interface CRUD untuk Movie
 * Menerapkan konsep OOP: Interface
 */
public interface ICRUDMovie {
    boolean tambah(Movie movie);
    List<Movie> getAll();
    boolean update(Movie movie);
    boolean delete(int id);
}
