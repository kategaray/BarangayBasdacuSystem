/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkgfinal;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Image;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;

import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.PageSize;


/**
 *
 * @author ERNEST
 */
public class CertificateGenerator {

 public static void generateCertificate(int requestId) {

    try {

        Connection con = DBConnection.getConnection();

        String sql =
                "SELECT * FROM certificate_requests WHERE id=?";

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, requestId);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            String name =
                    rs.getString("name");

            String address =
                    rs.getString("address");

            String purpose =
                    rs.getString("purpose");

            String type =
                    rs.getString("certificate_type");

            String dateIssued =
                    rs.getString("date_issued");

            // =====================================
            // FILE NAME
            // =====================================

            String fileName =
                    "Certificate_" + requestId + ".pdf";

            // =====================================
            // LEGAL SIZE BOND PAPER (8.5 x 13)
            // =====================================

            Document document =
        new Document(
                PageSize.A4,
                40,
                40,
                30,
                30
        );
            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(fileName)
            );

            document.open();

            // =====================================
            // LOGO
            // =====================================

            Image logo =
                    Image.getInstance(
                            "src/assets/logo_barangay1.png"
                    );

            logo.scaleAbsolute(70, 70);

            logo.setAlignment(Element.ALIGN_CENTER);

            document.add(logo);

            // =====================================
            // FONTS
            // =====================================

            Font headerFont =
                    FontFactory.getFont(
                            FontFactory.TIMES_BOLD,
                            11
                    );

            Font titleFont =
                    FontFactory.getFont(
                            FontFactory.TIMES_BOLD,
                            20
                    );

            Font bodyFont =
                    FontFactory.getFont(
                            FontFactory.TIMES_ROMAN,
                            13
                    );

            Font signFont =
                    FontFactory.getFont(
                            FontFactory.TIMES_BOLD,
                            12
                    );

            // =====================================
            // HEADER
            // =====================================

            Paragraph header =
                    new Paragraph(

                            "Republic of the Philippines\n"
                            + "Province of Bohol\n"
                            + "Municipality of Loon\n"
                            + "BARANGAY BASDACU\n",

                            headerFont
                    );

            header.setAlignment(Element.ALIGN_CENTER);

            document.add(header);

            // =====================================
            // OFFICE
            // =====================================

            Paragraph office =
                    new Paragraph(
                            "OFFICE OF THE BARANGAY CAPTAIN\n\n",
                            headerFont
                    );

            office.setAlignment(Element.ALIGN_CENTER);

            document.add(office);

            // =====================================
            // TITLE
            // =====================================

            Paragraph title =
                    new Paragraph(
                            type.toUpperCase(),
                            titleFont
                    );

            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);

            document.add(new Paragraph("\n"));

            // =====================================
            // BODY
            // =====================================

            Paragraph body =
                    new Paragraph(

                            "TO WHOM IT MAY CONCERN:\n\n"

                            + "     This is to certify that "
                            + name
                            + ", residing at "
                            + address
                            + ", Barangay Basdacu, Loon, Bohol, "
                            + "is a bonafide resident of this barangay.\n\n"

                            + "     This certification is issued upon "
                            + "his/her request for "
                            + purpose
                            + ".\n\n"

                            + "     Issued this "
                            + dateIssued
                            + " at Barangay Basdacu, Loon, Bohol.\n",

                            bodyFont
                    );

            body.setAlignment(Element.ALIGN_JUSTIFIED);

            body.setFirstLineIndent(30);

            body.setLeading(24f);

            document.add(body);

            // =====================================
            // SIGNATURE
            // =====================================

            document.add(new Paragraph("\n\n\n"));

            Paragraph captain =
                    new Paragraph(
                            "HON. VERANO SOLER\nBarangay Captain",
                            signFont
                    );

            captain.setAlignment(Element.ALIGN_RIGHT);

            document.add(captain);

            // =====================================
            // FOOTER
            // =====================================

            document.add(new Paragraph("\n\n\n"));

            Paragraph footer =
                    new Paragraph(

                            "O.R No. __________________\n"
                            + "Date Issued: ____________\n"
                            + "Doc. Stamp: ____________",

                            bodyFont
                    );

            footer.setAlignment(Element.ALIGN_LEFT);

            document.add(footer);

            // =====================================
            // CLOSE DOCUMENT
            // =====================================

            document.close();

            JOptionPane.showMessageDialog(
                    null,
                    "Certificate Generated Successfully!"
            );

            // =====================================
            // OPEN PDF
            // =====================================

            if (Desktop.isDesktopSupported()) {

                Desktop.getDesktop().open(
                        new File(fileName)
                );
            }
        }

        rs.close();
        pst.close();
        con.close();

    } catch (Exception e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                null,
                e.getMessage()
        );
    }
 }
    }
