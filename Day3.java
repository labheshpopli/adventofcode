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

    public static void main(String[] args) {

        String[] grid = {
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#"
        };

        System.out.println("Number of squares = " + countSquares(grid));
    }
}
