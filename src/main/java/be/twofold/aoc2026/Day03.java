package be.twofold.aoc2026;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

final class Day03 {
    static void main() {
        var lines = IOUtils.readInput("day03.txt").lines().toList();

        var input = new ArrayList<Point>();
        for (var y = 0; y < lines.size(); y++) {
            var line = lines.get(y);
            for (var x = 0; x < line.length(); x++) {
                if (line.charAt(x) == '#') {
                    input.add(new Point(x, y));
                }
            }
        }

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    private static int part1(List<Point> input) {
        var points = new HashSet<>(input);

        var squares = 0;
        var n = input.size();

        // Diagonals don't have a direction, so we take each explicit pair
        for (var i = 0; i < n - 1; i++) {
            var a = input.get(i);
            for (var j = i + 1; j < n; j++) {
                var b = input.get(j);

                // Check that we have a square
                var sx = Math.abs(b.x - a.x);
                var sy = Math.abs(b.y - a.y);
                if (sx <= 0 || sx != sy) {
                    continue;
                }

                // Make both other points, and see if we have them
                var c = new Point(a.x, b.y);
                var d = new Point(b.x, a.y);
                if (points.contains(c) && points.contains(d)) {
                    squares++;
                }
            }
        }

        // We have counted each diagonal twice, so divide by 2
        return squares / 2;
    }

    private static int part2(List<Point> input) {
        var points = new HashSet<>(input);

        var squares = 0;
        var n = input.size();

        // Sides do have a direction, so we take each pair in both directions
        for (var i = 0; i < n; i++) {
            var a = input.get(i);
            for (var j = 0; j < n; j++) {
                var b = input.get(j);
                if (i == j) {
                    continue;
                }

                // OK, now we have one side, so grab the vector between them
                var dx = b.x - a.x;
                var dy = b.y - a.y;

                // -dy, dx is that vector rotated 90 degrees clockwise (brings me back to FFTs lol)
                // Use that to make the other two points, and see if we have them
                var c = new Point(b.x - dy, b.y + dx);
                var d = new Point(a.x - dy, a.y + dx);
                if (points.contains(c) && points.contains(d)) {
                    squares++;
                }
            }
        }

        // We have counted each square four times, so divide by 4
        return squares / 4;
    }

    record Point(int x, int y) {
    }
}
