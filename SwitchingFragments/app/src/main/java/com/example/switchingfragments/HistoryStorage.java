package com.example.switchingfragments;

import android.content.Context;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class HistoryStorage {
    private static final String FILE_NAME = "history.txt";

    public static void saveResult(Context context, String result) {
        try (FileOutputStream out = context.openFileOutput(FILE_NAME, Context.MODE_APPEND)) {
            out.write((result + "\n").getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int[] getCounts(Context context) {
        int[] counts = new int[3];

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.openFileInput(FILE_NAME)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals("P1"))
                    counts[0]++;
                else if (line.equals("P2"))
                    counts[1]++;
                else if (line.equals("TIE"))
                    counts[2]++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return counts;
    }
}