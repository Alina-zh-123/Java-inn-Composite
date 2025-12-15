package com.zhilyuk.task2.composite;

public class TextCompositeLeaf implements TextComponent {
    private final char value;

    public TextCompositeLeaf(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    @Override
    public void add(TextComponent textComponent) {
    }

    @Override
    public void remove(TextComponent textComponent) {
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @Override
    public int count() {
        return 1;
    }
}
