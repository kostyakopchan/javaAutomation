package com.kostyakopchan.qa.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class CsvReader {

    public static Object[][] readCsv(String resourceName) {
        try (InputStreamReader reader = new InputStreamReader(
                CsvReader.class.getClassLoader().getResourceAsStream(resourceName))) {

            if (reader == null) {
                throw new RuntimeException("CSV file not found: " + resourceName);
            }

            try (CSVReader csvReader = new CSVReader(reader)) {
                List<String[]> lines = csvReader.readAll();

                if (lines.isEmpty()) {
                    return new Object[0][0];
                }

                int dataRows = lines.size() - 1;
                Object[][] data = new Object[dataRows][4];

                for (int i = 1; i < lines.size(); i++) {
                    String[] line = lines.get(i);
                    if (line.length >= 4) {
                        data[i - 1][0] = line[0];
                        data[i - 1][1] = line[1];
                        data[i - 1][2] = Boolean.parseBoolean(line[2]);
                        data[i - 1][3] = line[3];
                    }
                }
                return data;
            }
        } catch (IOException | CsvException e) {
            throw new RuntimeException("Failed to read CSV file: " + resourceName, e);
        }
    }
}