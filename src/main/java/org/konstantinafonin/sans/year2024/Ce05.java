package org.konstantinafonin.sans.year2024;

import common.Resources;

import java.io.FileOutputStream;

public class Ce05 {
    public static void main(String[] args) throws Exception {
        String line = Resources.readLines("sans/year2024/input_ce05.txt")[0];
        String[] bytesStrings = line.split(" ");
        FileOutputStream fileOutputStream = new FileOutputStream("output_ce05.txt");
        for (String byteString : bytesStrings) {
            fileOutputStream.write(Integer.valueOf(byteString.trim()));
        }
        fileOutputStream.close();
    }
}
