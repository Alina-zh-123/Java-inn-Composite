package com.zhilyuk.task2.parser.impl;

import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.composite.TextType;
import com.zhilyuk.task2.parser.AbstractTextParser;
import com.zhilyuk.task2.parser.TextParserSentence;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class TextParserParagraph extends AbstractTextParser {
    private static final Logger logger = LogManager.getLogger();
    private final AbstractTextParser successor = new TextParserSentence();
    private static final String PARAGRAPH_REGEX = "\\n+";

    @Override
    public TextComposite textParse(String text) {
        logger.debug("Start parsing text into paragraphs");
        TextComposite composite = new TextComposite(TextType.PARAGRAPH);
        String[] textParseParagraph = text.split(PARAGRAPH_REGEX);

        for (String paragraph : textParseParagraph) {
            TextComposite paragraphComposite = successor.textParse(paragraph);
            composite.add(paragraphComposite);
        }
        logger.info("Text parsed into '{}' paragraphs", textParseParagraph.length);
        return composite;
    }
}