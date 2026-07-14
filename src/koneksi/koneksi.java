/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
/**
 *
 * @author upppp
 */
public class koneksi {
    public static Connection getKoneksi() {
        Connection con = null;
        try {
            String url = "jdbc:mysql://localhost:3306/dbpadel";
            String user = "root"; 
            String pass = ""; // Sesuaikan password database XAMPP Anda
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi Database Gagal: " + e.getMessage());
        }
        return con;
    }
}