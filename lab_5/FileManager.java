
package lab_5;

import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class FileManager {

    // Task 1
    public static void findMaxWords(String path)
            throws IOException {

        String maxLine = "";
        int maxWords = 0;

        try (BufferedReader reader =
                     Files.newBufferedReader(Paths.get(path))) {

            String line;

            while ((line = reader.readLine()) != null) {

                int count = line.trim().isEmpty()
                        ? 0 : line.trim().split("\\s+").length;

                if (count > maxWords) {
                    maxWords = count;
                    maxLine = line;
                }
            }
        }

        System.out.println("Line: " + maxLine);
        System.out.println("Words: " + maxWords);
    }

    // Task 2: Save objects
    public static void saveShapes(Shape[] shapes, String path)
            throws IOException {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream(path))) {

            out.writeObject(shapes);
        }
    }

    // Task 2: Load objects
    public static Shape[] loadShapes(String path)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream(path))) {

            return (Shape[]) in.readObject();
        }
    }

    // Task 3: Encryption
    public static void encrypt(
            String input, String output, char key)
            throws IOException {

        checkPaths(input, output);

        try (Reader reader =
                     Files.newBufferedReader(Paths.get(input));

             FilterWriter writer = new FilterWriter(
                     Files.newBufferedWriter(Paths.get(output))) {

                 @Override
                 public void write(int c) throws IOException {
                     int encrypted = (c + key) & 0xFFFF;
                     out.write(String.format("%04X", encrypted));
                 }
             }) {

            int c;

            while ((c = reader.read()) != -1) {
                writer.write(c);
            }
        }
    }

    // Task 3: Decryption
    public static void decrypt(
            String input, String output, char key)
            throws IOException {

        checkPaths(input, output);

        try (FilterReader reader = new FilterReader(
                Files.newBufferedReader(Paths.get(input))) {

            @Override
            public int read() throws IOException {

                int c = in.read();

                if (c == -1) {
                    return -1;
                }

                StringBuilder hex = new StringBuilder();
                hex.append((char) c);

                for (int i = 0; i < 3; i++) {
                    c = in.read();

                    if (c == -1) {
                        throw new IOException("Invalid encrypted file");
                    }

                    hex.append((char) c);
                }

                int value = Integer.parseInt(hex.toString(), 16);

                return (value - key) & 0xFFFF;
            }
        };

             Writer writer =
                     Files.newBufferedWriter(Paths.get(output))) {

            int c;

            while ((c = reader.read()) != -1) {
                writer.write(c);
            }
        }
    }

    private static void checkPaths(String input, String output)
            throws IOException {

        Path a = Paths.get(input).toRealPath();
        Path b = Paths.get(output).toAbsolutePath().normalize();

        if (a.equals(b) ||
                (Files.exists(b) && Files.isSameFile(a, b))) {
            throw new IOException("Use different files");
        }
    }

    // Task 4
    public static void countTags(String address)
            throws IOException {

        Map<String, Integer> tags = new TreeMap<>();

        String html;

        try (InputStream in =
                     URI.create(address).toURL().openStream()) {

            html = new String(
                    in.readAllBytes(), StandardCharsets.UTF_8);
        }

        Pattern pattern = Pattern.compile(
                "<([a-zA-Z][a-zA-Z0-9-]*)\\b[^>]*>");

        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {

            String tag = matcher.group(1)
                    .toLowerCase(Locale.ROOT);

            tags.put(tag, tags.getOrDefault(tag, 0) + 1);
        }

        System.out.println("\nSorted alphabetically:");

        tags.forEach((tag, count) ->
                System.out.println(tag + ": " + count));

        System.out.println("\nSorted by frequency:");

        tags.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry ->
                        System.out.println(
                                entry.getKey() + ": " +
                                entry.getValue()));
    }
}
