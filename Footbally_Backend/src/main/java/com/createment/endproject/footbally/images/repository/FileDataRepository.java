package com.createment.endproject.footbally.images.repository;

import com.createment.endproject.footbally.images.entity.FileData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FileDataRepository extends JpaRepository<FileData, Integer> {


    Optional<FileData> findByName(String fileName);
}
