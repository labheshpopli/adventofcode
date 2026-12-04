import java.util.*;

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
        int rows = grid.length;
        int cols = grid[0].length();
        long orientedSquares = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r].charAt(c) != '#') {
                    continue;
                }

                for (int rowChange = -(rows - 1); rowChange <= rows - 1; rowChange++) {
                    for (int colChange = -(cols - 1); colChange <= cols - 1; colChange++) {
                        if (rowChange == 0 && colChange == 0) {
                            continue;
                        }

                        int adjacentRow = r + rowChange;
                        int adjacentCol = c + colChange;
                        int perpendicularRow = r - colChange;
                        int perpendicularCol = c + rowChange;
                        int oppositeRow = r + rowChange - colChange;
                        int oppositeCol = c + rowChange + colChange;

                        if (isTree(grid, adjacentRow, adjacentCol) &&
                            isTree(grid, perpendicularRow, perpendicularCol) &&
                            isTree(grid, oppositeRow, oppositeCol)) {
                            orientedSquares++;
                        }
                    }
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

    public static void main(String[] args) {

        String[] grid = {
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#"
        };

        System.out.println("Number of axis-aligned squares = " + countSquares(grid));
        System.out.println("Number of squares including rotated = " + countRotatedSquares(grid));
    }
}
