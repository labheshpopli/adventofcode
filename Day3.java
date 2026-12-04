import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day3 {

    public static long countSquares(String[] grid) {
        int rows = grid.length;
        int cols = grid[0].length();

        long squares = 0;

        // (r, c) is the top-left corner
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (grid[r].charAt(c) != '#') {
                    continue;
                }

                // s = side length of the square
                int maxSide = Math.min(rows - 1 - r, cols - 1 - c);

                for (int s = 1; s <= maxSide; s++) {

                    // Check the other three corners
                    if (grid[r].charAt(c + s) == '#' &&
                        grid[r + s].charAt(c) == '#' &&
                        grid[r + s].charAt(c + s) == '#') {

                        squares++;
                    }
                }
            }
        }

        return squares;
    }

    public static long countRotatedSquares(String[] grid) {
        List<int[]> treeCells = new ArrayList<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length(); col++) {
                if (grid[row].charAt(col) == '#') {
                    treeCells.add(new int[] {row, col});
                }
            }
        }

        long orientedSquares = 0;
        for (int[] corner : treeCells) {
            int row = corner[0];
            int col = corner[1];

            for (int[] adjacent : treeCells) {
                int rowChange = adjacent[0] - row;
                int colChange = adjacent[1] - col;
                if (rowChange == 0 && colChange == 0) {
                    continue;
                }

                int perpendicularRow = row - colChange;
                int perpendicularCol = col + rowChange;
                int oppositeRow = adjacent[0] - colChange;
                int oppositeCol = adjacent[1] + rowChange;

                if (isTree(grid, perpendicularRow, perpendicularCol) &&
                    isTree(grid, oppositeRow, oppositeCol)) {
                    orientedSquares++;
                }
            }
        }

        // Each square is encountered from each corner in two orientations.
        return orientedSquares / 8;
    }

    private static boolean isTree(String[] grid, int row, int col) {
        return row >= 0 && row < grid.length &&
                col >= 0 && col < grid[row].length() &&
                grid[row].charAt(col) == '#';
    }

    public static void main(String[] args) throws Exception {
        String[] grid = Files.readAllLines(Path.of("inputday3.txt"))
                .toArray(new String[0]);

        System.out.println("Number of squares including rotated = "
                + countRotatedSquares(grid));
    }
}
