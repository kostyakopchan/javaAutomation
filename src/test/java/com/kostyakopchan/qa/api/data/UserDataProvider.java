package com.kostyakopchan.qa.api.data;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.testng.annotations.DataProvider;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class UserDataProvider {

    @DataProvider(name = "userDataFromCsv")
    public static Object[][] provideUserDataFromCsv() throws IOException, CsvException {
        CSVReader reader = new CSVReader(new FileReader("src/test/resources/testdata/users.csv"));
        List<String[]> rows = reader.readAll();
        reader.close();

        Object[][] data = new Object[rows.size() - 1][2];
        for (int i = 1; i < rows.size(); i++) {
            data[i - 1][0] = rows.get(i)[0]; // name
            data[i - 1][1] = rows.get(i)[1]; // job
        }
        return data;
    }
}