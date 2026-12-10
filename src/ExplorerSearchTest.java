import static org.junit.Assert.*;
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

    // Add more tests here!
    // Come up with varied cases
}
