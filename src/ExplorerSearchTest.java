import static org.junit.Assert.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;

public class ExplorerSearchTest {
    @Test
    public void testReachableArea_someUnreachable() {
        int[][] island = {
            {1,1,1,3,1,1},
            {3,2,3,1,3,1},
            {1,1,1,1,3,3},
            {3,1,2,1,0,1},
            {1,1,1,2,1,1},
        };
        int actual = ExplorerSearch.reachableArea(island);
        assertEquals(14, actual);
    }

    @Test
    public void testReachableArea_allReachable() {
        int[][] island = {
            {1,1,1,1},
            {1,0,1,1},
            {1,1,1,1},
        };
        assertEquals(12, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_singleCell() {
        int[][] island = {{0}};
        assertEquals(1, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_surroundedByWaterAndMountains() {
        int[][] island = {
            {1,1,1,1,1},
            {1,2,3,2,1},
            {1,3,0,3,1},
            {1,2,3,2,1},
            {1,1,1,1,1},
        };
        assertEquals(1, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_diagonalFieldsNotReachable() {
        int[][] island = {
            {1,2,1},
            {3,0,3},
            {1,2,1},
        };
        assertEquals(1, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_singleRowBlockedByMountain() {
        int[][] island = {
            {1,1,0,1,3,1,1},
        };
        assertEquals(4, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_singleColumnBlockedByWater() {
        int[][] island = {
            {1},
            {2},
            {1},
            {0},
            {1},
        };
        assertEquals(3, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_startInCorner() {
        int[][] island = {
            {0,1,3},
            {1,2,1},
            {3,1,1},
        };
        assertEquals(3, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_windingPath() {
        int[][] island = {
            {0,1,1,1,1},
            {3,3,3,3,1},
            {1,1,1,1,1},
            {1,2,2,2,2},
            {1,1,1,1,1},
        };
        assertEquals(17, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_loopDoesNotDoubleCount() {
        int[][] island = {
            {1,1,1},
            {1,3,1},
            {0,1,1},
        };
        assertEquals(8, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_onlyWaterAndMountainsAroundStart() {
        int[][] island = {
            {2,2,2},
            {3,0,3},
            {2,2,2},
        };
        assertEquals(1, ExplorerSearch.reachableArea(island));
    }

    @Test
    public void testReachableArea_largeOpenIsland() {
        int[][] island = new int[50][50];
        for (int[] row : island) {
            java.util.Arrays.fill(row, 1);
        }
        island[25][25] = 0;
        assertEquals(2500, ExplorerSearch.reachableArea(island));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testReachableArea_noExplorer() {
        int[][] island = {
            {1,1},
            {1,1},
        };
        ExplorerSearch.reachableArea(island);
    }

    @Test
    public void testExplorerLocation_middle() {
        int[][] island = {
            {1,1,1},
            {1,0,1},
            {1,1,1},
        };
        assertArrayEquals(new int[]{1, 1}, ExplorerSearch.explorerLocation(island));
    }

    @Test
    public void testExplorerLocation_topLeftCorner() {
        int[][] island = {
            {0,1,1},
            {1,1,1},
        };
        assertArrayEquals(new int[]{0, 0}, ExplorerSearch.explorerLocation(island));
    }

    @Test
    public void testExplorerLocation_bottomRightCorner() {
        int[][] island = {
            {1,2,3},
            {3,2,0},
        };
        assertArrayEquals(new int[]{1, 2}, ExplorerSearch.explorerLocation(island));
    }

    @Test
    public void testExplorerLocation_singleCell() {
        int[][] island = {{0}};
        assertArrayEquals(new int[]{0, 0}, ExplorerSearch.explorerLocation(island));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExplorerLocation_noExplorer() {
        int[][] island = {
            {1,1,1},
            {2,3,1},
        };
        ExplorerSearch.explorerLocation(island);
    }

    @Test
    public void testPossibleMoves_allDirectionsOpen() {
        int[][] island = {
            {1,1,1},
            {1,0,1},
            {1,1,1},
        };
        Set<String> moves = toSet(ExplorerSearch.possibleMoves(island, new int[]{1, 1}));
        assertEquals(Set.of("0,1", "2,1", "1,0", "1,2"), moves);
    }

    @Test
    public void testPossibleMoves_allDirectionsBlocked() {
        int[][] island = {
            {1,2,1},
            {3,0,2},
            {1,3,1},
        };
        List<int[]> moves = ExplorerSearch.possibleMoves(island, new int[]{1, 1});
        assertTrue(moves.isEmpty());
    }

    @Test
    public void testPossibleMoves_noDiagonals() {
        int[][] island = {
            {1,3,1},
            {2,0,2},
            {1,3,1},
        };
        List<int[]> moves = ExplorerSearch.possibleMoves(island, new int[]{1, 1});
        assertTrue(moves.isEmpty());
    }

    @Test
    public void testPossibleMoves_topLeftCornerStaysOnIsland() {
        int[][] island = {
            {0,1},
            {1,1},
        };
        Set<String> moves = toSet(ExplorerSearch.possibleMoves(island, new int[]{0, 0}));
        assertEquals(Set.of("1,0", "0,1"), moves);
    }

    @Test
    public void testPossibleMoves_bottomRightCornerStaysOnIsland() {
        int[][] island = {
            {1,1},
            {1,0},
        };
        Set<String> moves = toSet(ExplorerSearch.possibleMoves(island, new int[]{1, 1}));
        assertEquals(Set.of("0,1", "1,0"), moves);
    }

    @Test
    public void testPossibleMoves_mixedWaterAndMountain() {
        int[][] island = {
            {1,2,1},
            {1,0,3},
            {1,1,1},
        };
        Set<String> moves = toSet(ExplorerSearch.possibleMoves(island, new int[]{1, 1}));
        assertEquals(Set.of("2,1", "1,0"), moves);
    }

    @Test
    public void testPossibleMoves_singleCellIsland() {
        int[][] island = {{0}};
        List<int[]> moves = ExplorerSearch.possibleMoves(island, new int[]{0, 0});
        assertTrue(moves.isEmpty());
    }

    @Test
    public void testPossibleMoves_fromFieldCanReturnToStart() {
        int[][] island = {
            {0,1,1},
        };
        Set<String> moves = toSet(ExplorerSearch.possibleMoves(island, new int[]{0, 1}));
        assertEquals(Set.of("0,0", "0,2"), moves);
    }

    // Converts a list of {row, col} locations to a set of "row,col" strings
    // so tests don't depend on the order moves are returned in
    private static Set<String> toSet(List<int[]> locations) {
        Set<String> result = new HashSet<>();
        for (int[] loc : locations) {
            result.add(loc[0] + "," + loc[1]);
        }
        return result;
    }
}
