/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;
/**
 *
 * @author ERNEST
 */

   public class ActionRenderer extends JPanel implements TableCellRenderer {

   JButton view = new JButton("View");
    JButton edit = new JButton("Edit");
    JButton delete = new JButton("Delete");

    public ActionRenderer() {
        // ✅ FIXED LAYOUT
        setLayout(new java.awt.GridLayout(1, 3, 5, 0));

        view.setBackground(new Color(0, 123, 255));
        view.setForeground(Color.WHITE);

        edit.setBackground(new Color(255, 193, 7));

        delete.setBackground(new Color(220, 53, 69));
        delete.setForeground(Color.WHITE);

        add(view);
        add(edit);
        add(delete);
    }

    @Override
    public Component getTableCellRendererComponent(
        JTable table, Object value, boolean isSelected,
        boolean hasFocus, int row, int column) {

        return this;
    }
}
