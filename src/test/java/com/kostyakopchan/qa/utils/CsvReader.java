package com.kostyakopchan.qa.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class CsvReader {
    public static Object[][] readCsv(String filePath) {
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<String[]> lines = reader.readAll();

            // Пропускаем заголовок
            Object[][] data = new Object[lines.size() - 1][4];

            for (int i = 1; i < lines.size(); i++) {
                String[] line = lines.get(i);
                data[i - 1][0] = line[0];  // username
                data[i - 1][1] = line[1];  // password
                data[i - 1][2] = Boolean.parseBoolean(line[2]);  // shouldSucceed
                data[i - 1][3] = line[3];  // description
            }

            return data;
        } catch (IOException | CsvException e) {
            throw new RuntimeException("Failed to read CSV file: " + filePath, e);
        }
    }
}