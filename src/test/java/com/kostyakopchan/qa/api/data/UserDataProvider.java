package com.kostyakopchan.qa.api.data;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.testng.annotations.DataProvider;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

/**
 * Provides test data for API tests from CSV files.
 *
 * <p>Reads user data from CSV files located in test resources directory.
 * Supports parallel test execution with thread-safe data provision.</p>
 *
 * @see org.testng.annotations.DataProvider
 * @since 1.0
 */
public class UserDataProvider {

    @DataProvider(name = "userDataFromCsv")
    public static Object[][] provideUserDataFromCsv() throws IOException, CsvException {

        InputStream inputStream = UserDataProvider.class.getClassLoader()
                .getResourceAsStream("testdata/users.csv");
        InputStreamReader streamReader = new InputStreamReader(inputStream);
        CSVReader reader = new CSVReader(streamReader);

        try (reader) {
            List<String[]> rows = reader.readAll();

            Object[][] data = new Object[rows.size() - 1][2];

            if (rows.size() < 2) {
                throw new RuntimeException("CSV file is empty or contains only header");
            }

            for (int i = 1; i < rows.size(); i++) {
                data[i - 1][0] = rows.get(i)[0]; // name
                data[i - 1][1] = rows.get(i)[1]; // job
            }

            return data;
        }
    }
}