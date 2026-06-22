package com.gestion.parc.service.impl;

import com.gestion.parc.entity.Materiel;
import com.gestion.parc.repository.MaterielRepository;
import com.gestion.parc.service.PdfService;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PdfServiceImpl implements PdfService {

    @Autowired
    private MaterielRepository materielRepository;

    @Override
    public ByteArrayOutputStream genererRapportMateriels() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            Paragraph titre = new Paragraph("RAPPORT INVENTAIRE - PARC INFORMATIQUE")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(18)
                    .setBold();
            document.add(titre);

            String dateFormatee = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            Paragraph dateGeneration = new Paragraph("Genere le " + dateFormatee)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(10)
                    .setItalic();
            document.add(dateGeneration);
            document.add(new Paragraph(" "));

            List<Materiel> materiels = materielRepository.findAll();

            Table table = new Table(UnitValue.createPercentArray(new float[]{15, 12, 18, 15, 15, 15}));
            table.setWidth(UnitValue.createPercentValue(100));

            DeviceRgb couleurEntete = new DeviceRgb(41, 128, 185);

            String[] entetes = {"Code", "Marque", "Modele", "Categorie", "Etat", "Statut"};
            for (String entete : entetes) {
                Cell cell = new Cell().add(new Paragraph(entete).setBold());
                cell.setBackgroundColor(couleurEntete);
                cell.setFontColor(ColorConstants.WHITE);
                table.addHeaderCell(cell);
            }

            for (Materiel m : materiels) {
                table.addCell(new Cell().add(new Paragraph(m.getCodeInventaire())));
                table.addCell(new Cell().add(new Paragraph(m.getMarque())));
                table.addCell(new Cell().add(new Paragraph(m.getModele())));
                table.addCell(new Cell().add(new Paragraph(
                        m.getCategorie() != null ? m.getCategorie().getNom() : "-")));
                table.addCell(new Cell().add(new Paragraph(m.getEtat().toString())));
                table.addCell(new Cell().add(new Paragraph(m.getStatut().toString())));
            }

            document.add(table);

            document.add(new Paragraph(" "));
            Paragraph total = new Paragraph("Total : " + materiels.size() + " equipement(s)")
                    .setBold();
            document.add(total);

            document.close();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la generation du PDF : " + e.getMessage());
        }

        return outputStream;
    }
}