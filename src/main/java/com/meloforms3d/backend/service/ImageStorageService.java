package com.meloforms3d.backend.service;

import net.coobird.thumbnailator.Thumbnails;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.UUID;

@Service
public class ImageStorageService {

    private static final double MAX_SIDE = 2000;

    private final Path uploadDir;

    public ImageStorageService(@Value("${app.upload-dir}") String uploadDir) {
        this.uploadDir = Path.of(uploadDir);
    }

    public String save(MultipartFile file) {
        String fileName = UUID.randomUUID() + ".jpg";
        try {
            double scale = Math.min(1, MAX_SIDE / getLargestSide(file));
            Files.createDirectories(uploadDir);
            try (InputStream input = file.getInputStream();
                 OutputStream output = Files.newOutputStream(uploadDir.resolve(fileName))) {
                Thumbnails.of(input)
                        .scale(scale)
                        .outputFormat("jpg")
                        .outputQuality(0.9)
                        .toOutputStream(output);
            }
            return fileName;
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save image", e);
        }
    }

    public void delete(String fileName) {
        try {
            Files.deleteIfExists(uploadDir.resolve(fileName));
        } catch (IOException e) {
            throw new UncheckedIOException("Could not delete image", e);
        }
    }

    private int getLargestSide(MultipartFile file) throws IOException {
        try (ImageInputStream input = ImageIO.createImageInputStream(file.getInputStream())) {
            Iterator<ImageReader> readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File must be a JPEG or PNG image");
            }
            ImageReader reader = readers.next();
            try {
                reader.setInput(input);
                return Math.max(reader.getWidth(0), reader.getHeight(0));
            } finally {
                reader.dispose();
            }
        }
    }
}