package com.example.mywordapp.core;

import com.example.mywordapp.data.Filename;
import com.example.mywordapp.data.Pair;
import com.example.mywordapp.props.Props;
import com.example.mywordapp.util.Util;

import java.util.*;
import java.util.function.Supplier;

public class WordsManager {

    public List<Pair> getNewSelected() {
        Supplier<String> filename = (Props.isRepeatLearned()) ? Filename::learned : Filename::current;
        List<Pair> source = FileOperator.loadFrom(filename);

        Set<Integer> indexes = new HashSet<>();
        while (indexes.size() < source.size() && indexes.size() < Props.getSize()) {
            indexes.add(new Random().nextInt(source.size()));
        }

        List<Pair> selected = new ArrayList<>();
        for (int i : indexes) {
            selected.add(source.get(i));
        }

        FileOperator.clear(Filename::selected);
        FileOperator.save(selected, Filename::selected);
        return selected;
    }

    public List<Pair> getSelected() {
        return FileOperator.loadFrom(Filename::selected);
    }

    public void addToCurrent(Pair data) {
        FileOperator.save(Util.toList(data), Filename::current);
    }

    public boolean isAlreadyExists(Pair data) {
        List<Pair> current = FileOperator.loadFrom(Filename::current);
        return current.contains(data);
    }

    public boolean isAlreadyExists(String data) {
        List<Pair> current = FileOperator.loadFrom(Filename::current);
        for (Pair pair : current){
            if(pair.contains(data)){
                return true;
            }
        }
        return false;
    }

    public void setAsLearned(Pair data) {
        deleteFromEverywhere(data);
        FileOperator.save(Util.toList(data), Filename::learned);
    }

    public void returnFromLearned(Pair data) {
        deleteFromEverywhere(data);
        FileOperator.save(Util.toList(data), Filename::current);
    }

    public void deleteFromEverywhere(Pair data) {
        for (Supplier<String> filename : containing(data)) {
            List<Pair> list = Util.remove(FileOperator.loadFrom(filename), data);
            FileOperator.clear(filename);
            FileOperator.save(list, filename);
        }
    }

    public void replaceEverywhere(Pair oldData, Pair newData) {
        for (Supplier<String> filename : containing(oldData)) {
            List<Pair> list = Util.replace(FileOperator.loadFrom(filename), oldData, newData);
            FileOperator.clear(filename);
            FileOperator.save(list, filename);
        }
    }

    private Set<Supplier<String>> containing(Pair data) {
        Set<Supplier<String>> filenames = new HashSet<>();
        if (FileOperator.loadFrom(Filename::current).contains(data)) {
            filenames.add(Filename::current);
        }
        if (FileOperator.loadFrom(Filename::selected).contains(data)) {
            filenames.add(Filename::selected);
        }
        if (FileOperator.loadFrom(Filename::learned).contains(data)) {
            filenames.add(Filename::learned);
        }
        return filenames;
    }
}