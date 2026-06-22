package com.gestion.parc.controller;

import com.gestion.parc.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayOutputStream;

@RestController
@RequestMapping("/api/rapports")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @GetMapping("/materiels/pdf")
    public ResponseEntity<byte[]> telechargerRapportMateriels() {
        ByteArrayOutputStream pdf = pdfService.genererRapportMateriels();

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=rapport_inventaire.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf.toByteArray());
    }
}