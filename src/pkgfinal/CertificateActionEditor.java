/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.io.File;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;

import javax.swing.table.TableCellEditor;
/**
 *
 * @author ERNEST
 */
    public class CertificateActionEditor extends AbstractCellEditor implements TableCellEditor {

      JPanel panel = new JPanel();

    JButton view = new JButton("View");
    JButton approve = new JButton("Approve");
    JButton print = new JButton("Print");

    JTable table;

    int row;

    public CertificateActionEditor(JTable table) {

        this.table = table;

        panel.setLayout(
                new FlowLayout(
                        FlowLayout.CENTER,
                        5,
                        0
                )
        );

        panel.add(view);
        panel.add(approve);
        panel.add(print);

        // =========================================
        // VIEW BUTTON
        // =========================================
        view.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id = Integer.parseInt(
                            table.getValueAt(row, 0)
                                    .toString()
                    );

                    Connection con =
                            DBConnection.getConnection();

                    String sql =
                            "SELECT pdf_path "
                            + "FROM certificate_requests "
                            + "WHERE id=?";

                    PreparedStatement pst =
                            con.prepareStatement(sql);

                    pst.setInt(1, id);

                    ResultSet rs =
                            pst.executeQuery();

                    if (rs.next()) {

                        String pdfPath =
                                rs.getString(
                                        "pdf_path"
                                );

                        if (pdfPath == null
                                || pdfPath.isEmpty()) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "PDF not found."
                            );

                            return;
                        }

                        File file =
                                new File(pdfPath);

                        if (file.exists()) {

                            Desktop.getDesktop()
                                    .open(file);

                        } else {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Certificate PDF not found."
                            );
                        }

                    }

                } catch (Exception ex) {

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }

                fireEditingStopped();
            }
        });

        // =========================================
        // APPROVE BUTTON
        // =========================================
        approve.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id = Integer.parseInt(
                            table.getValueAt(row, 0)
                                    .toString()
                    );

                    Connection con =
                            DBConnection.getConnection();

                    if (con == null) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Database connection failed."
                        );

                        return;
                    }

                    // =====================================
                    // UPDATE STATUS
                    // =====================================

                    String update =
                            "UPDATE certificate_requests "
                            + "SET status='Approved', "
                            + "date_issued=NOW() "
                            + "WHERE id=?";

                    PreparedStatement pst =
                            con.prepareStatement(update);

                    pst.setInt(1, id);

                    int updated =
                            pst.executeUpdate();

                    if (updated > 0) {

                        // =====================================
                        // GENERATE CERTIFICATE PDF
                        // =====================================

                        CertificateGenerator
                                .generateCertificate(id);

                        // =====================================
                        // SAVE PDF PATH
                        // =====================================

                        String pdfPath =
                                "Certificate_" + id + ".pdf";

                        String savePath =
                                "UPDATE certificate_requests "
                                + "SET pdf_path=? "
                                + "WHERE id=?";

                        PreparedStatement pst2 =
                                con.prepareStatement(
                                        savePath
                                );

                        pst2.setString(
                                1,
                                pdfPath
                        );

                        pst2.setInt(
                                2,
                                id
                        );

                        pst2.executeUpdate();

                        // =====================================
                        // UPDATE TABLE
                        // =====================================

                        table.setValueAt(
                                "Approved",
                                row,
                                4
                        );

                        JOptionPane.showMessageDialog(
                                null,
                                "Certificate Approved "
                                + "& Generated!"
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Approval failed."
                        );
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }

                fireEditingStopped();
            }
        });

        // =========================================
        // PRINT BUTTON
        // =========================================
        print.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    int id = Integer.parseInt(
                            table.getValueAt(row, 0)
                                    .toString()
                    );

                    String status =
                            table.getValueAt(row, 4)
                                    .toString();

                    // CHECK STATUS

                    if (!status.equalsIgnoreCase(
                            "Approved")) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Certificate is not approved yet."
                        );

                        return;
                    }

                    // =====================================
                    // GET PDF PATH
                    // =====================================

                    Connection con =
                            DBConnection.getConnection();

                    String sql =
                            "SELECT pdf_path "
                            + "FROM certificate_requests "
                            + "WHERE id=?";

                    PreparedStatement pst =
                            con.prepareStatement(sql);

                    pst.setInt(1, id);

                    ResultSet rs =
                            pst.executeQuery();

                    if (rs.next()) {

                        String pdfPath =
                                rs.getString(
                                        "pdf_path"
                                );

                        // CHECK NULL

                        if (pdfPath == null
                                || pdfPath.isEmpty()) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "PDF path not found."
                            );

                            return;
                        }

                        File file =
                                new File(pdfPath);

                        // CHECK FILE

                        if (file.exists()) {

                            Desktop.getDesktop()
                                    .print(file);

                        } else {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Certificate PDF not found."
                            );
                        }

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Request not found."
                        );
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }

                fireEditingStopped();
            }
        });
    }

    @Override
    public Object getCellEditorValue() {

        return "";
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table,
            Object value,
            boolean isSelected,
            int row,
            int column
    ) {

        this.row = row;

        return panel;
    }
}
