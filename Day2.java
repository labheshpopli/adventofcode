public class Day2 {
    public static int findDistance(String moveSequence) {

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

    public static void main(String[] args) {

        System.out.println(findDistance("obbvb"));   // 16
        System.out.println(findDistance("roygbv"));  // 11
        System.out.println(findDistance("vbgyor"));  // 30
        System.out.println(findDistance("vvvvvv"));  // 35
    }
}
