/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.TableCellRenderer;
/**
 *
 * @author ERNEST
 */

    public class CertificateActionRenderer extends JPanel implements TableCellRenderer {

    JButton view = new JButton("View");
    JButton approve = new JButton("Approve");

    public CertificateActionRenderer() {

        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));

        add(view);
        add(approve);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        return this;
    }
}

