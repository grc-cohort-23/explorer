import java.util.ArrayList;
import java.util.List;

public class ExplorerSearch {

    /**
     * Returns how much land area an explorer can reach on a rectangular island.
     * 
     * The island is represented by a rectangular int[][] that contains
     * ONLY the following nunbers:
     * 
     * '0': represents the starting location of the explorer
     * '1': represents a field the explorer can walk through
     * '2': represents a body of water the explorer cannot cross
     * '3': represents a mountain the explorer cannot cross
     * 
     * The explorer can move one square at a time: up, down, left, or right.
     * They CANNOT move diagonally.
     * They CANNOT move off the edge of the island.
     * They CANNOT move onto a a body of water or mountain.
     * 
     * This method should return the total number of spaces the explorer is able
     * to reach from their starting location. It should include the starting
     * location of the explorer.
     * 
     * For example
     * 
     * @param island the locations on the island
     * @return the number of spaces the explorer can reach
     */
    public static int reachableArea(int[][] island) {
        int[] start = explorerLocation(island);
        boolean[][] visited = new boolean[island.length][];
        for (int r = 0; r < island.length; r++) {
            visited[r] = new boolean[island[r].length];
        }
        return reachableArea(island, start, visited);
    }

    /**
     * Depth-first search that counts every unvisited, reachable location
     * starting from the current location.
     */
    private static int reachableArea(int[][] island, int[] current, boolean[][] visited) {
        int curR = current[0];
        int curC = current[1];

        if (visited[curR][curC]) return 0;
        visited[curR][curC] = true;

        int count = 1;
        for (int[] move : possibleMoves(island, current)) {
            count += reachableArea(island, move, visited);
        }
        return count;
    }

    /**
     * Finds the explorer's starting location (the cell containing 0).
     *
     * @param island the locations on the island
     * @return a two-element array {row, column} of the starting location
     * @throws IllegalArgumentException if there is no starting location
     */
    public static int[] explorerLocation(int[][] island) {
        for (int r = 0; r < island.length; r++) {
            for (int c = 0; c < island[r].length; c++) {
                if (island[r][c] == 0) {
                    return new int[]{r, c};
                }
            }
        }
        throw new IllegalArgumentException("No explorer starting location found");
    }

    /**
     * Returns the locations the explorer can step to from the given location.
     * Moves are one square up, down, left, or right; they must stay on the
     * island and cannot land on water (2) or a mountain (3).
     *
     * @param island the locations on the island
     * @param current a two-element array {row, column} of the current location
     * @return a list of {row, column} locations that can be moved to
     */
    public static List<int[]> possibleMoves(int[][] island, int[] current) {
        int curR = current[0];
        int curC = current[1];

        List<int[]> moves = new ArrayList<>();

        // up
        int newR = curR - 1;
        int newC = curC;
        if (newR >= 0 && isWalkable(island[newR][newC])) {
            moves.add(new int[]{newR, newC});
        }

        // down
        newR = curR + 1;
        newC = curC;
        if (newR < island.length && isWalkable(island[newR][newC])) {
            moves.add(new int[]{newR, newC});
        }

        // left
        newR = curR;
        newC = curC - 1;
        if (newC >= 0 && isWalkable(island[newR][newC])) {
            moves.add(new int[]{newR, newC});
        }

        // right
        newR = curR;
        newC = curC + 1;
        if (newC < island[newR].length && isWalkable(island[newR][newC])) {
            moves.add(new int[]{newR, newC});
        }

        return moves;
    }

    /**
     * Returns whether the explorer can stand on a cell with the given value.
     * Only fields (1) and the starting location (0) are walkable.
     */
    private static boolean isWalkable(int value) {
        return value == 0 || value == 1;
    }
}
