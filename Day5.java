import java.util.*;

public class Day5 {

    public static long calculateSum(String[] buttons) {
        Set<Long> visited = new HashSet<>();
        Set<Long> current = new HashSet<>();

        visited.add(0L);
        current.add(0L);

        // Maximum 3 button presses
        for (int press = 1; press <= 3; press++) {
            Set<Long> next = new HashSet<>();

            for (long value : current) {
                for (String button : buttons) {
                    long newValue = applyButton(value, button);

                    next.add(newValue);
                    visited.add(newValue);
                }
            }

            current = next;
        }

        long sum = 0;

        for (long value : visited) {
            sum += value;
        }

        return sum;
    }

    private static long applyButton(long value, String button) {

        // Backspace
        if (button.equals("bksp")) {
            return value / 10;
        }

        // Octal conversion
        if (button.equals("oct")) {
            return Long.parseLong(Long.toOctalString(value));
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

        // Digit replacement
        if (button.contains("->")) {
            String[] parts = button.split("->");

            String oldDigit = parts[0];
            String newDigit = parts[1];

            String result = Long.toString(value)
                    .replace(oldDigit, newDigit);

            return Long.parseLong(result);
        }

        // Append number
        if (value == 0) {
            return Long.parseLong(button);
        }

        return Long.parseLong(value + button);
    }

    public static void main(String[] args) {

        String[] buttons = {
            "9",
            "*9",
            "/2",
            "1->9",
            "oct",
            "bksp"
        };

        long result = calculateSum(buttons);

        System.out.println("Sum = " + result);
    }
}
