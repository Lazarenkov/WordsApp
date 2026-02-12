package com.example.mywordapp.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Util {

    private Util() {
    }

    public static List<String[]> toList(String[]... data) {
        List<String[]> dataList = new ArrayList<>();
        Collections.addAll(dataList, data);
        return dataList;
    }

    public static List<String[]> remove(List<String[]> list, String[] data) {
        list.removeIf(pair -> data[0].equals(pair[0]) & data[1].equals(pair[1]));
        return list;
    }

    public static List<String[]> removeEmptyLines(List<String[]> list) {
        list.removeIf(array -> array.length < 2);
        return list;
    }
}
