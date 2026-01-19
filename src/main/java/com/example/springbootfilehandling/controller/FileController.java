package com.example.springbootfilehandling.controller;

import com.example.springbootfilehandling.dto.FileResponse;
import com.example.springbootfilehandling.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/file")
public class FileController
{
    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<FileResponse> uploadFile(@RequestParam("file")MultipartFile file) throws Exception
    {
        String path = fileService.uploadFile(file);

        FileResponse response = new FileResponse(
                file.getOriginalFilename(),
                file.getContentType(),
                file.getSize(),
                path
        );

        return ResponseEntity.ok(response);
    }

}
