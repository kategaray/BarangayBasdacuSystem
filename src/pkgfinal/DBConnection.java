/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author ERNEST
 */
public class DBConnection {
public static Connection getConnection() {
    Connection conn = null;

    try {
    

     conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/final?useSSL=false&serverTimezone=UTC",
    "root",
    ""
        );

        System.out.println("Connected!");

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Connection Failed: " + e.getMessage());
    }

    return conn;
}
}
