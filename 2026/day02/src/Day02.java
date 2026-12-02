import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Day02 {
    public static void main(String[] args) throws IOException {
        List<String> lines = args.length > 0
            ? Files.readAllLines(Path.of(args[0]))
            : new BufferedReader(new InputStreamReader(System.in)).lines().toList();
        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static int calc_distance(String pattern, char start, char end){
        if (pattern.indexOf(start) == -1)
            return 0;

        int max = pattern.length();
        char this_start = start;
        int i = 0;
        while (pattern.charAt( % pattern.length()) != end){

        }
        return 0;
    }

    static long part1(List<String> lines) {
        return 0;
    }

    static long part2(List<String> lines) {
        return 0;
    }
}
