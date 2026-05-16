/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

        
package pkgfinal;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author ERNEST
 */

public class BackgroundPanel extends JPanel { // ✅ IMPORTANT

    private Image image;

    public BackgroundPanel() {
        image = new ImageIcon(getClass().getResource("/assets/Background.jpg")).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
    }
}
