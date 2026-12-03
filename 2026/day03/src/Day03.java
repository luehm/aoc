import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Day03 {
    public static void main(String[] args) throws IOException {
        List<String> lines = args.length > 0
            ? Files.readAllLines(Path.of(args[0]))
            : new BufferedReader(new InputStreamReader(System.in)).lines().toList();
        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static long part1(List<String> lines) {
        return 0;
    }

    static long part2(List<String> lines) {
        return 0;
    }
}
