package common;

import java.io.OutputStream;

public class Output {
    public static void print(char[][] matrix) {
        for (char[] chars : matrix) {
            System.out.println(new String(chars));
        }
    }

    public static void write(char[][] matrix, OutputStream outputStream) throws Exception {
        for (char[] chars : matrix) {
            String s = new String(chars);
            outputStream.write(s.getBytes());
            outputStream.write("\n".getBytes());
        }
    }
}
