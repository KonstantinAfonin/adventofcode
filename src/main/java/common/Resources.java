package common;

import java.io.IOException;
import java.io.InputStream;

public class Resources {
    public static byte[] readBytes(String resource) {
        try (InputStream inputStream = Resources.class.getClassLoader().getResourceAsStream(resource)) {
            if (inputStream == null) {
                throw new RuntimeException(String.format("Can't find %s resource", resource));
            }
            return inputStream.readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String[] readLines(String resource) {
        byte[] bytes = readBytes(resource);
        String string = new String(bytes);
        return string.split("\n");
    }

    public static char[][] readCharMatrix(String resource) {
        String[] lines = readLines(resource);
        return asCharMatrix(lines);
    }

    public static char[][] asCharMatrix(String[] lines) {
        char[][] result = new char[lines.length][lines[0].length()];
        for (int y = 0; y < lines.length; y++) {
            String line = lines[y];
            for (int x = 0; x < line.length(); x++) {
                char character = line.charAt(x);
                result[y][x] = character;
            }
        }

        return result;
    }
}
