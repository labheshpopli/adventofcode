import java.util.*;

public class Day1 {
    public static void main(String[] args) {

        int[] ids = {
            57, 57, 55, 57, 76, 78, 57,
            45, 43, 78, 43, 76, 43, 78,
            57, 45, 57, 76, 43, 43, 76
        };

        // Count how often each ID appears
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int id : ids) {
            frequency.put(id, frequency.getOrDefault(id, 0) + 1);
        }

        // Sort IDs by frequency, highest first
        List<Integer> sortedIds = new ArrayList<>(frequency.keySet());

        sortedIds.sort((a, b) ->
            Integer.compare(frequency.get(b), frequency.get(a))
        );

        // Get the three most common IDs
        int first = sortedIds.get(0);
        int second = sortedIds.get(1);
        int third = sortedIds.get(2);

        long result = (long) first * second * third;

        System.out.println("Top 3 IDs: "
                + first + ", " + second + ", " + third);

        System.out.println("Result: " + result);
    }
}
