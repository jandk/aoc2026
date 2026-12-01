package be.twofold.aoc2026;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

final class Day01 {
    static void main() {
        var input = IOUtils.readInput("day01.txt").lines()
                .map(Integer::parseInt)
                .toList();

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    private static int part1(List<Integer> input) {
        return three(input, true);
    }

    private static int part2(List<Integer> input) {
        return three(input, false);
    }

    private static int three(List<Integer> input, boolean reversed) {
        var comparator = Map.Entry.<Integer, Long>comparingByValue();
        if (reversed) {
            comparator = comparator.reversed();
        }

        return input.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(comparator)
                .limit(3)
                .reduce(1, (product, entry) -> product * entry.getKey(), (a, b) -> a * b);
    }
}
