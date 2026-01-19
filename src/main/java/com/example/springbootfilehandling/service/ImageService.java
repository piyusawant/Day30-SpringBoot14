package com.example.springbootfilehandling.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class ImageService
{
    @Value("${image.upload-dir}")
    private String imageDir;

    public String uploadImage(MultipartFile image) throws IOException
    {
        //Validate empty image
        if(image.isEmpty())
        {
            throw new RuntimeException("Image is Empty");
        }

        //Validate image format
        String contentType = image.getContentType();
        if(!contentType.equals("image/png") && !contentType.equals("image/jpeg"))
        {
            throw new RuntimeException("Only PNG and JPG images Allowed");
        }

        //Create directory if not exists
        Path path = Paths.get(imageDir);
        if(!Files.exists(path))
        {
            Files.createDirectories(path);
        }

        //Save image
        Path filePath = path.resolve(image.getOriginalFilename());
        Files.copy(image.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return filePath.toString();
    }
}
