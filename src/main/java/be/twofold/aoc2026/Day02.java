package be.twofold.aoc2026;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

final class Day02 {
    private static final String LABELS = "roygbv";
    private static final int TOTAL = LABELS.length();
    private static final Map<Character, Integer> INDICES = IntStream.range(0, TOTAL)
            .boxed()
            .collect(Collectors.toMap(LABELS::charAt, i -> i));

    static void main() {
        var input = IOUtils.readInput("day02.txt").strip().chars()
                .map(c -> INDICES.get((char) c))
                .boxed().toList();

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    private static int part1(List<Integer> input) {
        var total = 0;
        var location = 0;
        for (var next : input) {
            var step = next - location;
            if (step <= 0) {
                step += TOTAL;
            }
            total += step;
            location = next;
        }
        return total;
    }

    private static int part2(List<Integer> input) {
        var counts = new TreeMap<Integer, Integer>();
        input.forEach(i -> counts.merge(i, 1, Integer::sum));

        var reordered = new ArrayList<Integer>(input.size());
        for (var i = 0; i < counts.get(0); i++) {
            reordered.add(0);
        }

        counts.remove(0);
        var reversed = new TreeMap<Integer, Integer>(Comparator.reverseOrder());
        reversed.putAll(counts);
        for (var entry : reversed.entrySet()) {
            for (var i = 0; i < entry.getValue(); i++) {
                reordered.add(entry.getKey());
            }
        }
        return part1(reordered);
    }
}
