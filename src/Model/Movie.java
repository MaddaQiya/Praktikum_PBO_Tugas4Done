/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author madda
 */
/**
 * Model Movie
 * Menerapkan konsep OOP: Encapsulation (private fields + getter/setter)
 * Implements IMovie (Interface)
 */
public class Movie implements IMovie {

    // Encapsulation: private fields
    private int id;
    private String judul;
    private double alur;
    private double penokohan;
    private double akting;
    private double nilai;

    // Constructor kosong
    public Movie() {}

    // Constructor dengan parameter (tanpa id)
    public Movie(String judul, double alur, double penokohan, double akting) {
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.nilai = hitungNilai(alur, penokohan, akting);
    }

    // Constructor lengkap (dengan id)
    public Movie(int id, String judul, double alur, double penokohan, double akting) {
        this.id = id;
        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;
        this.nilai = hitungNilai(alur, penokohan, akting);
    }

    // Menghitung nilai rating
    public static double hitungNilai(double alur, double penokohan, double akting) {
        return (alur + penokohan + akting) / 3.0;
    }

    // Getter & Setter (Encapsulation)
    @Override
    public int getId() { return id; }

    @Override
    public void setId(int id) { this.id = id; }

    @Override
    public String getJudul() { return judul; }

    @Override
    public void setJudul(String judul) { this.judul = judul; }

    @Override
    public double getAlur() { return alur; }

    @Override
    public void setAlur(double alur) {
        this.alur = alur;
        this.nilai = hitungNilai(this.alur, this.penokohan, this.akting);
    }

    @Override
    public double getPenokohan() { return penokohan; }

    @Override
    public void setPenokohan(double penokohan) {
        this.penokohan = penokohan;
        this.nilai = hitungNilai(this.alur, this.penokohan, this.akting);
    }

    @Override
    public double getAkting() { return akting; }

    @Override
    public void setAkting(double akting) {
        this.akting = akting;
        this.nilai = hitungNilai(this.alur, this.penokohan, this.akting);
    }

    @Override
    public double getNilai() { return nilai; }

    @Override
    public String toString() {
        return "Movie{id=" + id + ", judul='" + judul + "', alur=" + alur
                + ", penokohan=" + penokohan + ", akting=" + akting + ", nilai=" + nilai + "}";
    }
}

