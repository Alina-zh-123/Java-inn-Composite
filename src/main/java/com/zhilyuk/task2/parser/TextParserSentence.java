package com.zhilyuk.task2.parser;

import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.composite.TextType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextParserSentence extends AbstractTextParser {
    private static final Logger logger = LogManager.getLogger();
    private final AbstractTextParser successor = new TextParserLexeme();
    private static final String SENTENCE_REGEX = "(?<=[.!?])\\s+";

    @Override
    public TextComposite textParse(String text) {
        logger.debug("Start parsing text into sentences");
        TextComposite composite = new TextComposite(TextType.SENTENCE);
        String[] textParseSentence = text.split(SENTENCE_REGEX);

        for (String sentence : textParseSentence) {
            TextComposite sentenceComposite = successor.textParse(sentence);
            composite.add(sentenceComposite);
        }
        logger.info("Text parsed into '{}' sentences", textParseSentence.length);
        return composite;
    }
}


