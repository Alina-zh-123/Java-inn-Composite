package com.zhilyuk.task2.parser.impl;

import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.composite.TextType;
import com.zhilyuk.task2.parser.TextParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextParserLexemeImpl implements TextParser {
    private static final Logger logger = LogManager.getLogger();
    private final TextParser successor = new TextParserWordImpl();
    private static final String LEXEME_REGEX = "\\s+";

    @Override
    public TextComposite textParse(String text) {
        logger.debug("Start parsing text into lexemes");
        TextComposite composite = new TextComposite(TextType.LEXEME);
        String[] textParseLexeme = text.split(LEXEME_REGEX);

        for (String lexeme : textParseLexeme) {
            TextComposite lexemeComposite = successor.textParse(lexeme);
            composite.add(lexemeComposite);
        }
        logger.info("Text parsed into '{}' lexemes", textParseLexeme.length);
        return composite;
    }
}
