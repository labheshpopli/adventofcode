import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Day2 {
    public static long findDistance(String moveSequence) {
        String movingSeq = "roygbv";
        int currentPos = 0;
        long totalDistance = 0;

        for (char nextMove : moveSequence.toCharArray()) {
            int nextPos = movingSeq.indexOf(nextMove);
            int distance = (nextPos - currentPos + 6) % 6;
            if (distance == 0) {
                distance = 6;
            }
            totalDistance += distance;
            currentPos = nextPos;
        }

        return totalDistance;
    }

    private static String readInput(String fileName) throws Exception {
        return Files.readString(Path.of(fileName)).trim();
    }

    public static int findMaximumDistance(String moveSequence) {
        String colors = "roygbv";
        int[] remaining = new int[colors.length()];

        for (char color : moveSequence.toCharArray()) {
            int index = colors.indexOf(color);
            if (index >= 0) {
                remaining[index]++;
            }
        }

        Map<String, Integer> memo = new HashMap<>();
        return maximumDistance(0, remaining, colors, memo);
    }

    private static int maximumDistance(int currentPos, int[] remaining,
                                       String colors, Map<String, Integer> memo) {
        boolean hasRemaining = false;
        StringBuilder key = new StringBuilder(currentPos + ":");

        for (int count : remaining) {
            key.append(count).append(',');
            if (count > 0) {
                hasRemaining = true;
            }
        }

        if (!hasRemaining) {
            return 0;
        }

        String state = key.toString();
        if (memo.containsKey(state)) {
            return memo.get(state);
        }

        int maximum = 0;
        for (int nextPos = 0; nextPos < remaining.length; nextPos++) {
            if (remaining[nextPos] == 0) {
                continue;
            }

            remaining[nextPos]--;
            int distance = (nextPos - currentPos + 6) % 6;
            if (distance == 0) {
                distance = 6;
            }

            int candidate = distance
                    + maximumDistance(nextPos, remaining, colors, memo);
            remaining[nextPos]++;

            maximum = Math.max(maximum, candidate);
        }

        memo.put(state, maximum);
        return maximum;
    }

    public static void main(String[] args) throws Exception {
        System.out.println(findDistance("obbvb")); // 16
        System.out.println(findDistance("roygbv")); // 11
        System.out.println(findDistance("vbgyor")); // 30
        System.out.println(findDistance("vvvvvv")); // 35

        String moveSequence = readInput("inputday2.txt");
        System.out.println(findDistance(moveSequence));
        System.out.println(findMaximumDistance(moveSequence));
    }
}
