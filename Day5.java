import java.util.*;

public class Day5 {

    public static long calculateSum(String[] buttons) {

        boolean[] visited = new boolean[10000];
        Queue<Integer> queue = new LinkedList<>();

        visited[0] = true;
        queue.add(0);

        long sum = 0;
        int count = 0;

        while (!queue.isEmpty()) {

            int current = queue.poll();

            sum += current;
            count++;

            for (String button : buttons) {

                long next = applyButton(current, button);

                // Screen supports only 4 digits
                if (next > 9999 || next < 0) {
                    continue;
                }

                int newValue = (int) next;

                if (!visited[newValue]) {
                    visited[newValue] = true;
                    queue.add(newValue);
                }
            }
        }

        System.out.println("Distinct numbers: " + count);

        return sum;
    }

    public static long applyButton(long value, String button) {

        // Backspace
        if (button.equals("bksp")) {
            return value / 10;
        }

        // Convert decimal to octal
        if (button.equals("oct")) {
            String octal = Long.toOctalString(value);
            return Long.parseLong(octal);
        }

        // Multiplication
        if (button.startsWith("*")) {
            long multiplier = Long.parseLong(button.substring(1));
            return value * multiplier;
        }

        // Division
        if (button.startsWith("/")) {
            long divisor = Long.parseLong(button.substring(1));
            return value / divisor;
        }

        // Replace digits
        if (button.contains("->")) {

            String[] parts = button.split("->");

            String result = Long.toString(value)
                    .replace(parts[0], parts[1]);

            return Long.parseLong(result);
        }

        // Append digit
        if (value == 0) {
            return Long.parseLong(button);
        }

        return Long.parseLong(value + button);
    }

    public static void main(String[] args) {

        String[] buttons = {
            "6",
            "oct",
            "*5",
            "0->3",
            "1->9",
            "*9",
            "bksp",
            "/2",
            "9"
        };

        long result = calculateSum(buttons);

        System.out.println("Sum = " + result);
    }
}
