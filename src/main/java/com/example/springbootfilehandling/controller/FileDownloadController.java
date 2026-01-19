package com.example.springbootfilehandling.controller;


import com.example.springbootfilehandling.exception.FileNotFoundException;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/file")
public class FileDownloadController
{
    private final String uploadDir = "uploads";

    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String filename)throws Exception
    {
        //Locate file path
        Path filePath = Paths.get(uploadDir).resolve(filename).normalize();

        //Load File as Resource
        Resource resource = new UrlResource(filePath.toUri());

        //Handle file not found
        if(!resource.exists())
        {
            throw new FileNotFoundException("file not found: " + filename);

        }

        //Set download headers
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}
