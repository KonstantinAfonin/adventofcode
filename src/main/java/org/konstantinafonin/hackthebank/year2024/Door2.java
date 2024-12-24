package org.konstantinafonin.hackthebank.year2024;

import common.Resources;

import java.util.Base64;

public class Door2 {
    public static void main(String[] args) {
        String base64Encoded = new String(Resources.readBytes("hackthebank/year2024/input_door2.txt"));
        System.out.println(new String(Base64.getDecoder().decode(base64Encoded)));
    }
}
