package com.example.mywordapp.data;

import java.util.Objects;

public class Pair {

    private String word1 = "";
    private String word2 = "";

    public Pair() {
    }

    public Pair(String word1, String word2) {
        this.word1 = word1;
        this.word2 = word2;
    }

    public void set(String word1, String word2) {
        this.word1 = word1;
        this.word2 = word2;
    }

    public String getWord1() {
        return word1;
    }

    public String getWord2() {
        return word2;
    }

    public Pair fromCSVLine(String line) {
        String[] data = line.split(";");
        if (data.length == 2) {
            word1 = data[0].trim();
            word2 = data[1].trim();
        }
        return this;
    }

    public boolean isEmpty() {
        return word1.isBlank() & word2.isBlank();
    }

    public String[] toStringArray() {
        return new String[]{word1, word2};
    }

    public Pair fromStringArray(String[] array) {
        word1 = array[0];
        word2 = array[1];
        return this;
    }

    @Override
    public String toString() {
        return word1 + ";" + word2;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pair pair = (Pair) o;
        return (Objects.equals(word1, pair.word1) && Objects.equals(word2, pair.word2)) | (Objects.equals(word1, pair.word2) && Objects.equals(word2, pair.word1));
    }

    @Override
    public int hashCode() {
        return Objects.hash(word1, word2);
    }
}
