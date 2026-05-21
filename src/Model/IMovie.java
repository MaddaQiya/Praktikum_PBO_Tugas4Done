/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model;

/**
 *
 * @author madda
 */
/**
 * Interface untuk entitas Movie
 * Menerapkan konsep OOP: Interface
 */
public interface IMovie {
    int getId();
    String getJudul();
    double getAlur();
    double getPenokohan();
    double getAkting();
    double getNilai();

    void setId(int id);
    void setJudul(String judul);
    void setAlur(double alur);
    void setPenokohan(double penokohan);
    void setAkting(double akting);
}