/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author madda
 */
import View.MovieView;
import javax.swing.SwingUtilities;

/**
 * Main class - Entry point aplikasi Movie
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MovieView view = new MovieView();
            view.setVisible(true);
        });
    }
}
