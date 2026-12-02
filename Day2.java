public class Day2 {
    public static int findDistance(String moveSequence) {
        int horizontal = 0;
        int vertical = 0;

        for (char move : moveSequence.toUpperCase().toCharArray()) {
            switch (move) {
                case 'R':
                    horizontal++;
                    break;
                case 'L':
                    horizontal--;
                    break;
                case 'U':
                    vertical++;
                    break;
                case 'D':
                    vertical--;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid move: " + move);
            }
        }

        return Math.abs(horizontal) + Math.abs(vertical);
    }
}
