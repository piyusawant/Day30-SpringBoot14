package com.example.springbootfilehandling.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class PdfService
{
    @Value("${pdf.storage-dir}")
    private String pdfDir;

    public String generatePdf() throws Exception
    {
        //Create Folder if not Exists
        Path path = Paths.get(pdfDir);
        if(!Files.exists(path))
        {
            Files.createDirectories(path);
        }
        String fileName = "student.pdf";
        String filePath = pdfDir + "/" + fileName;

        //Create PDF Document
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(filePath));

        document.open();

        // Add Dynamic Content
        document.add(new Paragraph("Student Info"));
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Name : Priyanka"));
        document.add(new Paragraph("Email: priyanka@gmail.com"));
        document.add(new Paragraph("Department: IT"));

        document.close();
        return fileName;
    }
}
