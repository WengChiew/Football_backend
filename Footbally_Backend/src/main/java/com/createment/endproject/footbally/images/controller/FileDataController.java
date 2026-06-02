package com.createment.endproject.footbally.images.controller;

import com.createment.endproject.footbally.images.service.FileDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/images")
public class FileDataController {

    @Autowired
            private FileDataService fileDataService;

    @GetMapping("/getImage/{id}")
    public ResponseEntity<?> downloadImageFromFileSystem(@PathVariable Integer id) throws IOException{
        byte[] imageData = fileDataService.downloadImageFromFileSystem(id);
        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.valueOf("image/png"))
                .body(imageData);
    }


    @PostMapping("/uploadImage")
    public ResponseEntity<?> uploadImageToFileSystem(@RequestParam("image")MultipartFile file) throws IOException{
        String uploadImage = fileDataService.uploadImageToFileSystem(file);
        return ResponseEntity.status(HttpStatus.OK)
                .body(uploadImage);
    }
}
