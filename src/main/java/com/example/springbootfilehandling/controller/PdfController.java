package com.example.springbootfilehandling.controller;

import com.example.springbootfilehandling.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/pdf")
public class PdfController
{
    @Autowired
    private PdfService pdfService;

    // Generate PDF
    @PostMapping("/generate")
    public ResponseEntity<String> generatePdf() throws Exception
    {
        String fileName = pdfService.generatePdf();
        return ResponseEntity.ok("PDF Generated: " + fileName);
    }

    //Download PDF
    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadPdf(@PathVariable String fileName) throws Exception
    {
        try {
            Path filePath = Paths.get("pdfs").resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment;fileName=\"" + resource.getFilename() + "\"")
                    .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
                    .body(resource);
        }catch(Exception e)
        {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }


}
