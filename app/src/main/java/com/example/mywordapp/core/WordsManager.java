package com.example.mywordapp.core;

import com.example.mywordapp.data.Filename;
import com.example.mywordapp.util.Util;

import java.util.*;

public class WordsManager {

    public List<String[]> getNewSelected() {
        List<String[]> current = FileOperator.loadFrom(Filename::current);

        Set<Integer> indexes = new HashSet<>();
        while (indexes.size() < current.size() && indexes.size() < 20) {
            indexes.add(new Random().nextInt(current.size()));
        }

        List<String[]> selected = new ArrayList<>();
        for (int i : indexes) {
            selected.add(current.get(i));
        }

        FileOperator.clear(Filename::selected);
        FileOperator.save(selected, Filename::selected);
        return selected;
    }

    public List<String[]> getSelected() {
        return FileOperator.loadFrom(Filename::selected);
    }

    public void addToCurrent(String[] data) {
        FileOperator.save(Util.toList(data), Filename::current);
    }

    public void setAsLearned(String[] data) {
        FileOperator.save(Util.toList(data), Filename::learned);

        List<String[]> current = Util.remove(FileOperator.loadFrom(Filename::current), data);
        FileOperator.clear(Filename::current);
        FileOperator.save(current, Filename::current);

        List<String[]> selected = Util.remove(FileOperator.loadFrom(Filename::selected), data);
        FileOperator.clear(Filename::selected);
        FileOperator.save(selected, Filename::selected);
    }

    public void deleteFromEverywhere(String[] data) {
        List<String[]> current = Util.remove(FileOperator.loadFrom(Filename::current), data);
        FileOperator.clear(Filename::current);
        FileOperator.save(current, Filename::current);

        List<String[]> selected = Util.remove(FileOperator.loadFrom(Filename::selected), data);
        FileOperator.clear(Filename::selected);
        FileOperator.save(selected, Filename::selected);

        List<String[]> learned = Util.remove(FileOperator.loadFrom(Filename::learned), data);
        FileOperator.clear(Filename::learned);
        FileOperator.save(learned, Filename::learned);
    }

    public void replaceEverywhere(String[] oldData, String[] newData) {
        deleteFromEverywhere(oldData);
        FileOperator.save(Util.toList(newData), Filename::current);
        FileOperator.save(Util.toList(newData), Filename::selected);
    }
}