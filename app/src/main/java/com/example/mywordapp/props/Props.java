package com.example.mywordapp.props;

import com.example.mywordapp.core.FileOperator;
import com.example.mywordapp.data.Filename;
import com.example.mywordapp.data.Pair;

import java.util.List;

public class Props {

    private static boolean repeatLearned;
    private static int size = 20;
    private static boolean wasChanges;

    private Props() {
    }

    public static boolean isRepeatLearned() {
        return repeatLearned;
    }

    public static void setRepeatLearned(boolean value) {
        Props.repeatLearned = value;
    }

    public static int getSize() {
        return size;
    }

    public static void setSize(int value) {
        Props.size = value;
    }

    public static String getWords() {
        List<Pair> selected = FileOperator.loadFrom(Filename::selected);
        StringBuilder builder = new StringBuilder();
        for (Pair pair : selected) {
            builder.append(pair.getForeign()).append(", ");
        }
        return builder.toString();
    }

    public static void wasChanged() {
        wasChanges = true;
    }

    public static boolean wasChanges() {
        if (!wasChanges) {
            return false;
        }
        wasChanges = false;
        return true;
    }
}
