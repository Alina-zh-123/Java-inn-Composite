package com.zhilyuk.task2.composite;

public interface TextComponent {
    void add(TextComponent textComponent);
    void remove(TextComponent textComponent);
    String toString();
    int count();
}
