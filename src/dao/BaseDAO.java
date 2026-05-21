/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author madda
 */
import java.sql.Connection;

/**
 * Base DAO class
 * Menerapkan konsep OOP: Inheritance — kelas induk yang diwarisi MovieDAO
 */
public abstract class BaseDAO {

    /**
     * Mengambil koneksi database dari DBConnection
     */
    protected Connection getConn() {
        return DBConnection.getConnection();
    }
}
