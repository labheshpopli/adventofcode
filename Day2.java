public class Day2 {
    public static int findDistance(String moveSequence) {

        String movingSeq = "roygbv";
        int current = 0;
        long totalDistance = 0;

        for (char instruction : program.toCharArray()) {

            int next = colors.indexOf(instruction);

            if (next == -1) {
                throw new IllegalArgumentException(
                    "Invalid waypoint color: " + instruction
                );
            }

            int distance = (next - current + 6) % 6;

            // Same color means going to the NEXT occurrence
            if (distance == 0) {
                distance = 6;
            }

            totalDistance += distance;
            current = next;
        }

        return totalDistance;
    }

    public static void main(String[] args) {

        System.out.println(calculateDistance("obbvb"));   // 16
        System.out.println(calculateDistance("roygbv"));  // 11
        System.out.println(calculateDistance("vbgyor"));  // 30
        System.out.println(calculateDistance("vvvvvv"));  // 35
    }
}
