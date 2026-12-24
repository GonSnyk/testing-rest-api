package com.example.demo.controller;

import org.springframework.http.MediaType;
import org.springframework.web.util.HtmlUtils;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Slf4j
@RestController
public class PathTraversalController {


    @GetMapping("/file")
    public String readFile(@RequestParam String filename) throws IOException {
        log.info("Getting File requested");
        Path baseDir = Path.of("/tmp").normalize();
        Path safePath = baseDir.resolve(filename).normalize();
        if (!safePath.startsWith(baseDir)) {
            throw new IllegalArgumentException("Invalid file name");
        }
        return HtmlUtils.htmlEscape(Files.readString(safePath));
    }


    @GetMapping(value = "/file", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> readFile_secure(@RequestParam String filename) throws IOException {

        Path baseDir = Path.of("/tmp").normalize();
        Path path = baseDir.resolve(filename).normalize();
        if (!path.startsWith(baseDir)) {
            throw new IllegalArgumentException("Invalid file name");
        }

        log.info("File Path: {}", path);

        String content = Files.readString(path);

        return ResponseEntity
                .ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(content);
    }
}
