package org.konstantinafonin.sans.year2024;

import common.Resources;

import java.io.FileOutputStream;
import java.util.Base64;

public class Sans {
    public static void main(String[] args) throws Exception {

        String source = "11000110 00010100 01100110 10100010 00000110 01110011 11110100 11010111 00110110 01010110 11100100 01010100 10010110 00010110 01000110 11100110 01010110 11100100 00110010 11010111 00110111 10000011 00100011 10000011 00000000 11100100";
        FileOutputStream fileOutputStream = new FileOutputStream("bytes.txt");
        for (String byteString : source.split(" ")) {

        }

//        FileOutputStream fileOutputStream = new FileOutputStream("output_ne02.txt");
//
//        String line = Resources.readLines("sans/year2024/input_ne02.txt")[0];
//        String[] hexadecimals = line.split(":");
//
//        for (String hex : hexadecimals) {
//
//            fileOutputStream.write(("" + Integer.valueOf(hex.substring(2), 16) + " ").getBytes());
//        }
//
//        fileOutputStream.close();
    }
}
