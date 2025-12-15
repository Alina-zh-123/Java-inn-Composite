package com.zhilyuk.task2.parser.impl;

import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.composite.TextType;
import com.zhilyuk.task2.parser.TextParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class TextParserArticleImpl implements TextParser {
    private static final Logger logger = LogManager.getLogger();
    private final TextParser successor = new TextParserSentenceImpl();
    private static final String ARTICLE_REGEX = "\\n+";

    @Override
    public TextComposite textParse(String text) {
        logger.debug("Start parsing text into articles");
        TextComposite composite = new TextComposite(TextType.ARTICLE);
        String[] textParseArticle = text.split(ARTICLE_REGEX);

        for (String article : textParseArticle) {
            TextComposite articleComposite = successor.textParse(article);
            composite.add(articleComposite);
        }
        logger.info("Text parsed into '{}' articles", textParseArticle.length);
        return composite;
    }
}