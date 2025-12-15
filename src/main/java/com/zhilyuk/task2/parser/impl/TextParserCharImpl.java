package com.zhilyuk.task2.parser.impl;

import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.composite.TextCompositeLeaf;
import com.zhilyuk.task2.composite.TextType;
import com.zhilyuk.task2.parser.TextParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextParserCharImpl implements TextParser {
    private static final Logger logger = LogManager.getLogger();
    public TextComposite textParse(String text) {
        logger.debug("Start parsing text into chars");
        TextComposite composite = new TextComposite(TextType.CHAR);
        char[] textParserChar = text.toCharArray();

        for (char ch : textParserChar) {
            TextCompositeLeaf textCompositeLeaf = new TextCompositeLeaf(ch);
            composite.add(textCompositeLeaf);
        }
        logger.info("Text parsed into '{}' chars", textParserChar.length);
        return composite;
    }
}
