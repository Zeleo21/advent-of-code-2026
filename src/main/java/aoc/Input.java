package aoc;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class Input {
    private Input() {}

    public static List<String> read(int day) {
        String path = "/inputs/day%02d.txt".formatted(day);
        System.out.println("Day 01, path " + path);
        try (InputStream in = Input.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Missing input file: src/main/resources" + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
