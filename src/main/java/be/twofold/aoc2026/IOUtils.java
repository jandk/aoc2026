package be.twofold.aoc2026;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

final class IOUtils {
    private IOUtils() {
    }

    static String readInput(String name) {
        try (var in = IOUtils.class.getResourceAsStream("/" + name)) {
            return new String(Objects.requireNonNull(in).readAllBytes());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
