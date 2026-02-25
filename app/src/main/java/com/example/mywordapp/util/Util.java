package com.example.mywordapp.util;

import com.example.mywordapp.data.Pair;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Util {

    private Util() {
    }

    public static List<Pair> toList(Pair... data) {
        List<Pair> dataList = new ArrayList<>();
        Collections.addAll(dataList, data);
        return dataList;
    }

    public static List<Pair> remove(List<Pair> list, Pair data) {
        list.removeIf(data::equals);
        return list;
    }

    public static List<Pair> replace(List<Pair> list, Pair oldData, Pair newData) {
        if (list.contains(oldData)) {
            list.removeIf(oldData::equals);
            list.add(newData);
        }
        return list;
    }

    public static List<Pair> removeEmptyLines(List<Pair> list) {
        list.removeIf(Pair::isEmpty);
        return list;
    }
}
