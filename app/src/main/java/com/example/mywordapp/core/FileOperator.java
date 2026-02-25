package com.example.mywordapp.core;

import android.os.Environment;
import com.example.mywordapp.data.Pair;
import com.example.mywordapp.exceptions.BadFileException;
import com.example.mywordapp.util.Util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class FileOperator {

    private FileOperator() {
    }

    public static void save(List<Pair> list, Supplier<String> filename) {
        Util.removeEmptyLines(list);
        try {
            File dir = new File(Environment.getExternalStorageDirectory(), "/Words");
            File outputFile = new File(dir, filename.get());
            FileWriter writer = new FileWriter(outputFile, true);
            for (Pair pair : list) {
                writer.append(pair.toString()).append("\n");
            }
            writer.flush();
            writer.close();
        } catch (IOException e) {
            throw new BadFileException(filename.get() + " file writing error");
        }
    }

    public static List<Pair> loadFrom(Supplier<String> filename) {
        List<Pair> list = new ArrayList<>();
        try {
            File dir = new File(Environment.getExternalStorageDirectory(), "/Words");
            File inputFile = new File(dir, filename.get());

            if (inputFile.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                String line;
                while ((line = reader.readLine()) != null) {
                    list.add(new Pair().fromCSVLine(line));
                }
                reader.close();
            }
        } catch (Exception e) {
            throw new BadFileException(filename.get() + " file reading error");
        }
        Util.removeEmptyLines(list);
        return list;
    }

    public static void clear(Supplier<String> filename) {
        try {
            File dir = new File(Environment.getExternalStorageDirectory(), "/Words");
            File outputFile = new File(dir, filename.get());
            FileWriter writer = new FileWriter(outputFile);
            writer.write("");
            writer.flush();
            writer.close();
        } catch (IOException e) {
            throw new BadFileException(filename.get() + " file writing error");
        }
    }
}
