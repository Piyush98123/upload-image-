package com.example.uploader.controller;

import com.example.uploader.service.ImageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("images", imageService.listAll());
        return "upload";
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("files") List<MultipartFile> files) {
        imageService.uploadImages(files);
        return "redirect:/";
    }
}
