package com.smartlostfound.backend;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class ImageUploadController {

    @PostMapping("/upload-image")
    public String uploadImage(@RequestParam("file") MultipartFile file) {

        try {
            if (file.isEmpty()) {
                return "Please select an image!";
            }

            String fileName = file.getOriginalFilename();

            if (fileName == null) {
                return "Invalid file!";
            }
            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(file.getOriginalFilename());
            Files.write(filePath, file.getBytes());

            return "Image uploaded successfully: "
                    + file.getOriginalFilename();

        } catch (IOException e) {
            return "Image upload failed!";
        }
    }
}