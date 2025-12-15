package com.zhilyuk.task2.reader.impl;

import com.zhilyuk.task2.reader.TextReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TextReaderImpl implements TextReader {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public String textReadFromFile(String path) throws IOException {
        if (path == null || path.isBlank()) {
            logger.error("Path is incorrect '{}'", path);
            throw new IllegalArgumentException("Path is incorrect!");
        }
        try {
            logger.info("Input file '{}' data read", path);
            return Files.readString(Paths.get(path));
        } catch (IOException e) {
            logger.error("Input file '{}' read error", path);
            throw new IOException("Input file read error!", e);
        }
    }
}
