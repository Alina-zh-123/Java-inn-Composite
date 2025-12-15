package com.zhilyuk.task2.composite;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class TextComposite implements TextComponent {
    private static final Logger logger = LogManager.getLogger();
    private final List<TextComponent> textComposite = new ArrayList<>();
    private final TextType textType;

    public TextComposite(TextType textType) {
        this.textType = textType;
    }

    public List<TextComponent> getTextComposite() {
        return textComposite;
    }

    public TextType getTextType() {
        return textType;
    }

    @Override
    public void add(TextComponent textComponent) {
        textComposite.add(textComponent);
        logger.debug("TextComponent '{}' added", textComponent);
    }

    @Override
    public void remove(TextComponent textComponent) {
        textComposite.remove(textComponent);
        logger.debug("TextComponent '{}' removed", textComponent);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (TextComponent textComponent : textComposite) {
            sb.append(textComponent.toString());
            if (textType == TextType.ARTICLE) {
                sb.append('\t');
            }
            else if (textType == TextType.SENTENCE) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override
    public int count() {
        int res = 0;
        for (TextComponent textComponent : textComposite) {
            res += textComponent.count();
        }
        return res;
    }
}
