package com.zhilyuk.task2.reader;

import java.io.IOException;

public interface TextReader {
    String textReadFromFile(String path) throws IOException;
}
