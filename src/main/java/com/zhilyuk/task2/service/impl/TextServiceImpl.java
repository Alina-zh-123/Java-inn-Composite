package com.zhilyuk.task2.service.impl;

import com.zhilyuk.task2.composite.TextComponent;
import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.composite.TextType;
import com.zhilyuk.task2.service.TextService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class TextServiceImpl implements TextService {
    private static final Logger logger = LogManager.getLogger();

    public int countSentencesSameWords(TextComposite textComposite) {

        return 0;
    }

    public void printByNumberLexemes(TextComposite textComposite) {
        Map<String, Integer> lexemesCount = new HashMap<>();
        for (TextComponent sentenceComponent : textComposite.getTextComposite()) {
            if (!(sentenceComponent instanceof TextComposite sentenceComposite
                    && sentenceComposite.getTextType() == TextType.SENTENCE)) {
                continue;
            }

            int count = 0; for (TextComponent child : sentenceComposite.getTextComposite()) {
                if (child instanceof TextComposite c && c.getTextType() == TextType.LEXEME) {
                    count++;
                }
            }
            lexemesCount.put(sentenceComposite.toString(), count);
        }
        List<Map.Entry<String, Integer>> lexemesCountSorted = new ArrayList<>(lexemesCount.entrySet());
        lexemesCountSorted.sort(Map.Entry.comparingByValue());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/output.txt", true))) {
            for (Map.Entry<String, Integer> e : lexemesCountSorted) {
                writer.write(e.getKey() + " -> " + e.getValue());
                writer.write("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException("Output file error!", e);
        }
    }

    public void printSwapFirstLastLexemes(TextComposite textComposite) {
        for (TextComponent sentenceComponent : textComposite.getTextComposite()) {
            if (!(sentenceComponent instanceof TextComposite sentenceComposite
                    && sentenceComposite.getTextType() == TextType.SENTENCE)) {
                continue;
            }

            List<TextComponent> lexemes = sentenceComposite.getTextComposite();
            if (lexemes.size() > 1) {
                TextComponent first = lexemes.get(0);
                TextComponent last = lexemes.get(lexemes.size() - 1);

                lexemes.set(0, last);
                lexemes.set(lexemes.size() - 1, first);
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/output.txt", true))) {
                writer.write(sentenceComponent.toString());
                writer.write(" ");
            } catch (IOException e) {
                throw new RuntimeException("Output file error!", e);
            }
        }
    }
}
