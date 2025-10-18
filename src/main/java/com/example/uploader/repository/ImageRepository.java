package com.example.uploader.repository;

import com.example.uploader.entity.ImageRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<ImageRecord, Long> {
}
