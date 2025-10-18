package com.example.uploader.service;

import com.example.uploader.entity.ImageRecord;
import com.example.uploader.repository.ImageRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.Future;

@Service
public class ImageService {

    private final ImageRepository repository;

    public ImageService(ImageRepository repository) {
        this.repository = repository;
    }

    public void uploadImages(List<MultipartFile> files) {
        files.forEach(file -> {
            String s3Url = "https://s3.amazonaws.com/fake-bucket/" + UUID.randomUUID() + "-" + file.getOriginalFilename();
            ImageRecord record = new ImageRecord();
            record.setFilename(file.getOriginalFilename());
            record.setS3Url(s3Url);
            record.setStatus("PENDING");
            repository.save(record);

            // process asynchronously
            processImageAsync(record.getId());
        });
    }

    @Async("taskExecutor")
    public Future<Void> processImageAsync(Long id) {
        try {
            ImageRecord record = repository.findById(id).orElseThrow();
            record.setStatus("PROCESSING");
            repository.save(record);

            // simulate processing work (resize, analyze, etc.)
            Thread.sleep(2000);

            record.setStatus("COMPLETE");
            repository.save(record);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AsyncResult<>(null);
    }

    public List<ImageRecord> listAll() {
        return repository.findAll();
    }
}
