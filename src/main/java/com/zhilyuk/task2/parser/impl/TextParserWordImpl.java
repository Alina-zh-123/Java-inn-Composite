package com.zhilyuk.task2.parser.impl;

import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.composite.TextType;
import com.zhilyuk.task2.parser.TextParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;

public class TextParserWordImpl implements TextParser {
    private static final Logger logger = LogManager.getLogger();
    private final TextParser successor = new TextParserCharImpl();
    private static final String WORD_REGEX = "[\\s;,.!?]+";

    @Override
    public TextComposite textParse(String text) {
        logger.debug("Start parsing text into words");
        TextComposite composite = new TextComposite(TextType.WORD);
        String[] textParseWord = text.split(WORD_REGEX);

        for (String word : textParseWord) {
            TextComposite wordComposite = successor.textParse(word);
            composite.add(wordComposite);
        }
        logger.info("Text parsed into '{}' words", textParseWord.length);
        return composite;
    }
}
