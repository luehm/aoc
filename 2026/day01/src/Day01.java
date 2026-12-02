import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Day01 {

    public static <K, V extends Comparable<V>> NavigableMap<K, V> valueSort(final Map<K, V> map) {
        Comparator<K> valueComparator = (k1, k2) -> {
            int comp = map.get(k2).compareTo(map.get(k1));
            return comp == 0 ? 1 : comp;
        };

        NavigableMap<K, V> sorted = new TreeMap<K, V>(valueComparator);
        sorted.putAll(map);
        return sorted;
    }

    public static void main(String[] args) throws IOException {
        List<String> lines = args.length > 0
            ? Files.readAllLines(Path.of(args[0]))
            : new BufferedReader(new InputStreamReader(System.in)).lines().toList();
        System.out.println("Part 1: " + part1(lines));
        System.out.println("Part 2: " + part2(lines));
    }

    static long part1(List<String> lines) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (String line : lines) {
            map.merge(Integer.parseInt(line), 1, (oldValue, value) -> oldValue + value);
        }
        long result = valueSort(map).entrySet().stream()
                .limit(3)
                .mapToLong(e -> e.getKey())
                .reduce(1, (a, b) -> a * b);
        return result;
    }

    static long part2(List<String> lines) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (String line : lines) {
            map.merge(Integer.parseInt(line), 1, Integer::sum);
        }
        long result = valueSort(map).descendingMap().entrySet().stream()
                .limit(3)
                .mapToLong(e -> e.getKey())
                .reduce(1, (a, b) -> a * b);
        return result;
    }
}
