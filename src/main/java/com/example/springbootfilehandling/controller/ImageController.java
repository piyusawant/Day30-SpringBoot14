package com.example.springbootfilehandling.controller;

import com.example.springbootfilehandling.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/image")
public class ImageController
{
    @Autowired
    private ImageService imageService;

    //Upload Image
    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("image")MultipartFile image) throws Exception
    {
        imageService.uploadImage(image);
        return ResponseEntity.ok("Image Uploaded SuccessFully");
    }

    //Display Image in Browser
    @GetMapping("/view/{imageName}")
    public ResponseEntity<Resource> viewImage(@PathVariable String imageName)throws Exception
    {
        Path imagePath = Paths.get("images").resolve(imageName);
        Resource resource = new UrlResource(imagePath.toUri());

        if(!resource.exists())
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG)//browser displays image
                .body(resource);
    }

}
