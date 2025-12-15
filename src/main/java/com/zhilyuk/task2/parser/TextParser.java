package com.zhilyuk.task2.parser;

import com.zhilyuk.task2.composite.TextComposite;

public interface TextParser {
    TextComposite textParse(String text);
}
