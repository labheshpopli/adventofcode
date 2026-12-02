import java.nio.file.Files;
import java.nio.file.Path;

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

    public static void main(String[] args) throws Exception {
        System.out.println(findDistance("obbvb")); // 16
        System.out.println(findDistance("roygbv")); // 11
        System.out.println(findDistance("vbgyor")); // 30
        System.out.println(findDistance("vvvvvv")); // 35

        String moveSequence = readInput("inputday2.txt");
        System.out.println(findDistance(moveSequence));
    }
}
