package be.twofold.aoc2026;

final class Day03 {
    static void main() {
        var lines = IOUtils.readInput("day03.txt").lines().toList();
        int height = lines.size();
        int width = lines.getFirst().length();
        boolean[][] input = new boolean[height][width];

        for (int y = 0; y < lines.size(); y++) {
            for (int x = 0; x < width; x++) {
                input[y][x] = lines.get(y).charAt(x) == '#';
            }
        }


        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    private static int part1(boolean[][] input) {
        int height = input.length;
        int width = input[0].length;

        int squares = 0;
        for (int y0 = 0; y0 < height - 1; y0++) {
            for (int x0 = 0; x0 < width - 1; x0++) {
                if (!input[y0][x0]) {
                    continue;
                }

                for (int y1 = y0 + 1; y1 < height; y1++) {
                    if (!input[y1][x0]) {
                        continue;
                    }
                    for (int x1 = x0 + 1; x1 < width; x1++) {
                        if (!input[y0][x1]) {
                            continue;
                        }
                        if (input[y1][x1]) {
                            if (y1 - y0 == x1 - x0) {
                                squares++;
                            }
                        }
                    }
                }
            }
        }
        return squares;
    }

    private static int part2(boolean[][] input) {
        return 0;
    }
}
