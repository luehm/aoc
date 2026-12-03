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

    static char next_char(char c, String pattern){
        int index = pattern.indexOf(c);
        if (index == -1)
            return '\0';
        return pattern.charAt((index + 1) % pattern.length());
    }

    static char furthest_char(char c, String pattern, int offset){
        int index = pattern.indexOf(c);
        if (index == -1)
            return '\0';
        return pattern.charAt((pattern.length() - offset + index) % pattern.length());
    }

    static int calc_distance(String pattern, char start, char end){
        if (pattern.indexOf(start) == -1 || pattern.indexOf(end) == -1)
            return 0;

        char this_start = start;
        int count = 1;
        while (next_char(this_start, pattern) != end){
            count++;
            this_start = next_char(this_start, pattern);
        }
        return count;
    }

    static long part1(List<String> lines) {
        String pattern = "roygbv";
        char start = pattern.charAt(0);
        String path = lines.get(0);
        long total_distance = 0;
        for (int i = 0; i < path.length(); i++){
            total_distance += calc_distance(pattern, start, path.charAt(i));
            start = path.charAt(i);
        }

        return total_distance;
    }

    static long part2(List<String> lines) {
        String pattern = "roygbv";
        char start = pattern.charAt(0);
        StringBuilder path = new StringBuilder(lines.get(0));
        StringBuilder new_path = new StringBuilder();
        int path_length = path.length();
        for (int i = 0; i < path_length; i++){
            for(int j = 0; j < pattern.length(); j++){
                char furthest = furthest_char(start, pattern, j);
                if(path.indexOf(String.valueOf(furthest)) != -1) {
                    new_path.append(furthest);
                    path.deleteCharAt(path.indexOf(String.valueOf(furthest)));
                    start = furthest;
                    break;
                }
            }
        }

        long total_distance = 0;
        start = new_path.charAt(0);
        for (int i = 0; i < new_path.length(); i++){
            total_distance += calc_distance(pattern, start, new_path.charAt(i));
            start = new_path.charAt(i);
        }
        return total_distance;
    }
}
