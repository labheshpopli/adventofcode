import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Day1 {
    public static void main(String[] args) {
        Map<Long, Integer> counts = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLong()) {
            long id = scanner.nextLong();
            counts.put(id, counts.getOrDefault(id, 0) + 1);
        }

        List<Map.Entry<Long, Integer>> ranked = new ArrayList<>(counts.entrySet());
        ranked.sort((first, second) -> {
            int byCount = second.getValue().compareTo(first.getValue());
            return byCount != 0
                    ? byCount
                    : second.getKey().compareTo(first.getKey());
        });

        long product = 1;
        for (int index = 0; index < 3 && index < ranked.size(); index++) {
            product *= ranked.get(index).getKey();
        }

        System.out.println(product);
    }
}
