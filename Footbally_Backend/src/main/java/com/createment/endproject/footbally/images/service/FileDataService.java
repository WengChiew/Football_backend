package com.createment.endproject.footbally.images.service;

import com.createment.endproject.footbally.images.entity.FileData;
import com.createment.endproject.footbally.images.repository.FileDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

@Service
public class FileDataService {

    @Autowired
    private FileDataRepository fileDataRepository;

    @Value("${file.upload.directory}")
    private String folder_path;


    public String uploadImageToFileSystem(MultipartFile file) throws IOException{
        String filePath = folder_path + file.getOriginalFilename();

        FileData fileData = fileDataRepository.save(FileData.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .filePath(filePath).build());


        file.transferTo(new File(filePath));

        if(fileData != null){
            return "file uploaded succesfully : " + filePath;
        }
        return null;
    }


    public byte[] downloadImageFromFileSystem(Integer id) throws IOException {

        FileData fileData = fileDataRepository.findById(id).get();
        String filePath=fileData.getFilePath();
        byte[] images = Files.readAllBytes(new File(filePath).toPath());
        return images;
    }
}
