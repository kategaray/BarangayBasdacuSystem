/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;
import java.awt.Component;
import java.awt.FlowLayout;

import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;
import javax.swing.table.DefaultTableModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author ERNEST
 */

    public class ActionEditor extends AbstractCellEditor implements TableCellEditor {

    
    JPanel panel = new JPanel();
    JButton view = new JButton("View");
    JButton edit = new JButton("Edit");
    JButton delete = new JButton("Delete");

    JTable table; // IMPORTANT

    public ActionEditor() {
        // ✅ FIXED LAYOUT
    panel.setLayout(new java.awt.GridLayout(1, 3, 5, 0));

    view.setBackground(new java.awt.Color(0, 123, 255));
    view.setForeground(java.awt.Color.WHITE);

    edit.setBackground(new java.awt.Color(255, 193, 7));

    delete.setBackground(new java.awt.Color(220, 53, 69));
    delete.setForeground(java.awt.Color.WHITE);
    
    view.setBackground(new java.awt.Color(0, 123, 255));
view.setForeground(java.awt.Color.WHITE);

edit.setBackground(new java.awt.Color(255, 193, 7));

delete.setBackground(new java.awt.Color(220, 53, 69));
delete.setForeground(java.awt.Color.WHITE);

// button sizes
view.setPreferredSize(new java.awt.Dimension(65, 30));
edit.setPreferredSize(new java.awt.Dimension(65, 30));
delete.setPreferredSize(new java.awt.Dimension(80, 30));

    panel.add(view);
    panel.add(edit);
    panel.add(delete);

    // ✅ VIEW
    view.addActionListener(e -> {

    fireEditingStopped();

    int row = table.getSelectedRow();

    if (row < 0) return;

    String id = table.getValueAt(row, 0).toString();
    String resident = table.getValueAt(row, 1).toString();
    String subject = table.getValueAt(row, 2).toString();
    String description = table.getValueAt(row, 3).toString();
    String status = table.getValueAt(row, 4).toString();
    String date = table.getValueAt(row, 5).toString();

    JOptionPane.showMessageDialog(
            null,
            "Complaint ID: " + id +
            "\nResident ID: " + resident +
            "\nSubject: " + subject +
            "\nDescription: " + description +
            "\nStatus: " + status +
            "\nDate: " + date,
            "Complaint Details",
            JOptionPane.INFORMATION_MESSAGE
    );
});


        // ✅ EDIT BUTTON (placeholder)
      edit.addActionListener(e -> {

    fireEditingStopped();

    int row = table.getSelectedRow();

    if (row < 0) return;

    int id = Integer.parseInt(table.getValueAt(row, 0).toString());

    String[] options = {"Pending", "Resolved", "Rejected"};

    String newStatus = (String) JOptionPane.showInputDialog(
            null,
            "Select Status",
            "Update Complaint",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]
    );

    if (newStatus != null) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE complaints SET status=? WHERE id=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, newStatus);
            pst.setInt(2, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Status Updated!");

            // update table immediately
            table.setValueAt(newStatus, row, 4);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(null, ex.getMessage());

        }
    }
});

        // ✅ DELETE BUTTON (with confirmation)
       delete.addActionListener(e -> {

    fireEditingStopped();

    int row = table.getSelectedRow();

    if (row < 0) return;

    int id = Integer.parseInt(table.getValueAt(row, 0).toString());

    int confirm = JOptionPane.showConfirmDialog(
            null,
            "Delete this complaint?",
            "Confirm",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM complaints WHERE id=?";

            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Complaint Deleted!");

            ((DefaultTableModel) table.getModel()).removeRow(row);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(null, ex.getMessage());

        }
    }
});
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {

        this.table = table; // VERY IMPORTANT
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return null;
    }
private String getDescriptionFromDB(int id) {
    String description = "";

    try {
        Connection con = DBConnection.getConnection(); // your connection class

        String sql = "SELECT description FROM complaints WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            description = rs.getString("description");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return description;
}
}