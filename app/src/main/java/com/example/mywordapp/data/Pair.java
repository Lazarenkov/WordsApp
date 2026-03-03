package com.example.mywordapp.data;

import java.util.Objects;

public class Pair {

    private String foreign = "";
    private String vernacular = "";

    public Pair() {
    }

    public Pair(String foreign, String vernacular) {
        set(foreign, vernacular);
    }

    public void set(String foreign, String vernacular) {
        this.foreign = foreign.trim();
        this.vernacular = vernacular.trim();
    }

    public String getForeign() {
        return foreign;
    }

    public String getVernacular() {
        return vernacular;
    }

    public Pair fromCSVLine(String line) {
        String[] data = line.split(";");
        if (data.length == 2) {
            foreign = data[0].trim();
            vernacular = data[1].trim();
        }
        return this;
    }

    public boolean isEmpty() {
        return foreign.isBlank() & vernacular.isBlank();
    }

    public boolean isPartlyEmpty() {
        return foreign.isBlank() ^ vernacular.isBlank();
    }

    public String[] toStringArray() {
        return new String[]{foreign, vernacular};
    }

    public Pair fromStringArray(String[] array) {
        foreign = array[0];
        vernacular = array[1];
        return this;
    }

    @Override
    public String toString() {
        return foreign + ";" + vernacular;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pair object = (Pair) o;
        return (foreign.equalsIgnoreCase(object.foreign) && vernacular.equalsIgnoreCase(object.vernacular)) | (foreign.equalsIgnoreCase(object.vernacular) && vernacular.equalsIgnoreCase(object.foreign));
    }

    public boolean contains(Object o){
        if (o == null || o.getClass() != String.class) return false;
        String object = ((String) o).trim();
        return (foreign.equalsIgnoreCase(object) || vernacular.equalsIgnoreCase(object));
    }

    @Override
    public int hashCode() {
        return Objects.hash(foreign, vernacular);
    }
}
