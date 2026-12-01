import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1 {
    public static void main(String[] args) throws Exception {
        int[] sampleIds = {
            57, 57, 55, 57, 76, 78, 57,
            45, 43, 78, 43, 76, 43, 78,
            57, 45, 57, 76, 43, 43, 76
        };

        System.out.println("Sample IDs:");
        printTopThree(sampleIds);

        int[] ids = readIds("inputday1.txt");

        System.out.println("inputday1.txt:");
        printTopThree(ids);
    }

    private static void printTopThree(int[] ids) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int id : ids) {
            frequency.put(id, frequency.getOrDefault(id, 0) + 1);
        }

        List<Integer> sortedIds = new ArrayList<>(frequency.keySet());
        sortedIds.sort((first, second) ->
                Integer.compare(frequency.get(second), frequency.get(first))
        );

        int first = sortedIds.get(0);
        int second = sortedIds.get(1);
        int third = sortedIds.get(2);

        long result = (long) first * second * third;

        System.out.println("Top 3 IDs: " + first + ", " + second + ", " + third);
        System.out.println("Result: " + result);
    }

    private static int[] readIds(String fileName) throws Exception {
        String input = Files.readString(Path.of(fileName)).trim();
        String[] values = input.split(",");
        int[] ids = new int[values.length];

        for (int index = 0; index < values.length; index++) {
            ids[index] = Integer.parseInt(values[index].trim());
        }

        return ids;
    }
}
