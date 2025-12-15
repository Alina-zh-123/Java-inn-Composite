package com.zhilyuk.task2.service.impl;

import com.zhilyuk.task2.composite.TextComponent;
import com.zhilyuk.task2.composite.TextComposite;
import com.zhilyuk.task2.service.TextService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextServiceImpl implements TextService {
    private static final Logger logger = LogManager.getLogger();

    public int countSentencesSameWords(TextComposite textComposite) {

    }

    public void printByNumberLexemes(TextComposite textComposite) {

    }

    public void printSwapFirstLastLexemes(TextComposite textComposite) {
        for (TextComponent sentenceComponent  : textComposite.getTextComposite()) {
            if (!(sentenceComponent instanceof TextComposite sentenceComposite)) {
                continue;
            }

            List<TextComponent> lexemes = sentenceComposite.getTextComposite();
            if (lexemes.size() > 1) {
                TextComponent first = lexemes.get(0);
                TextComponent last = lexemes.get(lexemes.size() - 1);

                lexemes.set(0, last);
                lexemes.set(lexemes.size() - 1, first);
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt", true))) {
                writer.write(sentenceComponent.toString());
                writer.write(" ");
            } catch (IOException e) {
                throw new RuntimeException("Output file error!", e);
            }
        }
    }
}
