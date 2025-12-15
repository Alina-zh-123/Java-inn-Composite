package com.zhilyuk.task2.service;

import com.zhilyuk.task2.composite.TextComposite;

public interface TextService {
    int countSentencesSameWords(TextComposite textComposite);
    void printByNumberLexemes(TextComposite textComposite);
    void printSwapFirstLastLexemes(TextComposite textComposite);
}
