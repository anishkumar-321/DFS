import org.example.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.*;

public class Test {


    @org.junit.jupiter.api.Test
    public void testEmptyGraph() {
        assertFalse(PathExistsInAGraph.pathExists(0, new int[][]{}, 0, 4));
    }
    @org.junit.jupiter.api.Test
    public void testSrcEqualsDest() {
        assertTrue(PathExistsInAGraph.pathExists(5, new int[][]{}, 2, 2));
    }
    @org.junit.jupiter.api.Test
    public void testPathExists() {
        int[][] edges = {{0,1},{1,2},{2,3}};
        assertTrue(PathExistsInAGraph.pathExists(4, edges, 0, 3));
    }
    @org.junit.jupiter.api.Test
    public void testPathDoesNotExist() {
        int[][] edges = {{0,1},{2,3}};
        assertFalse(PathExistsInAGraph.pathExists(4, edges, 0, 3));
    }


    @org.junit.jupiter.api.Test
    void testFullyConnected() {
        int[][] matrix = {{1,1,1}, {1,1,1}, {1,1,1}};
        assertEquals(1, ConnectedComponents.findConnectedComponents(matrix));
    }
    @org.junit.jupiter.api.Test
    void testFullyDisconnected() {
        int[][] matrix = {{1,0,0}, {0,1,0}, {0,0,1}};
        assertEquals(3, ConnectedComponents.findConnectedComponents(matrix));
    }
    @org.junit.jupiter.api.Test
    void testMultipleComponents() {
        int[][] matrix = {{1,1,0}, {1,1,0}, {0,0,1}};
        assertEquals(2, ConnectedComponents.findConnectedComponents(matrix));
    }
    @org.junit.jupiter.api.Test
    void testSingleNode() {
        int[][] matrix = {{1}};
        assertEquals(1, ConnectedComponents.findConnectedComponents(matrix));
    }
    @org.junit.jupiter.api.Test
    void testChainGraph() {
        int[][] matrix = {
                {1,1,0,0},
                {1,1,1,0},
                {0,1,1,1},
                {0,0,1,1}
        };
        assertEquals(1, ConnectedComponents.findConnectedComponents(matrix));
    }


    @org.junit.jupiter.api.Test
    void testSimpleExist() {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };

        assertTrue(WordSearch.exist(board, "ABCCED"));
        assertTrue(WordSearch.exist(board, "SEE"));
    }
    @org.junit.jupiter.api.Test
    void testWordDoesNotExist() {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };

        assertFalse(WordSearch.exist(board, "ABCB"));
    }

    @org.junit.jupiter.api.Test
    void testSingleCellMatch() {
        char[][] board = {{'A'}};
        assertTrue( WordSearch.exist(board, "A"));
    }


        @org.junit.jupiter.api.Test
    void testNormalFill() {
        int[][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };

        int[][] expected = {
                {2, 2, 2},
                {2, 2, 0},
                {2, 0, 1}
        };

        int[][] result = FloodFillAlgorithm.findFloodFillAlgorithm(image, 1, 1, 2);
        assertArrayEquals(expected, result);
    }
    @org.junit.jupiter.api.Test
    void testStartingPixelAlreadyNewColor() {
        int[][] image = {
                {2, 2},
                {2, 2}
        };
        int[][] expected = {
                {2, 2},
                {2, 2}
        };
        int[][] result = FloodFillAlgorithm.findFloodFillAlgorithm(image, 0, 0, 2);
        assertArrayEquals(expected, result);
    }


    @org.junit.jupiter.api.Test
    void testSingleCellImage() {
        int[][] image = {{5}};
        int[][] expected = {{9}};

        int[][] result = FloodFillAlgorithm.findFloodFillAlgorithm(image, 0, 0, 9);
        assertArrayEquals(expected, result);
    }
    @org.junit.jupiter.api.Test
    void testNoAdjacentSameColor() {
        int[][] image = {
                {3, 1, 4},
                {6, 2, 5},
                {9, 7, 8}
        };

        int[][] expected = {
                {3, 1, 4},
                {6, 0, 5},
                {9, 7, 8}
        };

        int[][] result = FloodFillAlgorithm.findFloodFillAlgorithm(image, 1, 1, 0);
        assertArrayEquals(expected, result);
    }
    @org.junit.jupiter.api.Test
    void testLargeAllSameColor() {
        int[][] image = {
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1}
        };

        int[][] expected = {
                {3, 3, 3, 3},
                {3, 3, 3, 3},
                {3, 3, 3, 3}
        };
        int[][] result = FloodFillAlgorithm.findFloodFillAlgorithm(image, 0, 0, 3);
        assertArrayEquals(expected, result);
    }

    @org.junit.jupiter.api.Test
    void testNormalCase() {
        int[] nums = {2, 3, 5};
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(3, 5)
        );

        List<List<Integer>> result = SubsetsEqualsTarget.getSubsets(nums, 8);

        assertEquals(expected.size(), result.size());
    }

    @org.junit.jupiter.api.Test
    void testMultipleCombinations() {
        int[] nums = {1, 2, 3};
        List<List<Integer>> expected = Arrays.asList(
                Arrays.asList(3),
                Arrays.asList(1, 2)
        );

        List<List<Integer>> result = SubsetsEqualsTarget.getSubsets(nums, 3);

        assertEquals(expected.size(), result.size());
    }

    @org.junit.jupiter.api.Test
    void testNoSubsetFound() {
        int[] nums = {4, 5, 6};
        List<List<Integer>> result = SubsetsEqualsTarget.getSubsets(nums, 3);
        assertTrue(result.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void testEmptyArray() {
        int[] nums = {};
        List<List<Integer>> result = SubsetsEqualsTarget.getSubsets(nums, 0);

        assertEquals(1, result.size());
        assertEquals(Collections.emptyList(), result.get(0));
    }

    @org.junit.jupiter.api.Test
    void testTargetZero() {
        int[] nums = {5, 1, 2};
        List<List<Integer>> result = SubsetsEqualsTarget.getSubsets(nums, 0);

        assertEquals(1, result.size());
        assertEquals(Collections.emptyList(), result.get(0));
    }






    @org.junit.jupiter.api.Test
    public void testSimpleCycle() {
        int[][] matrix = {
                {0,1,0},
                {0,0,1},
                {1,0,0}
        };
        assertTrue(DetectACycleInDirectedGraph.findCycle(matrix));
    }

    @org.junit.jupiter.api.Test
    public void testNoCycle() {
        int[][] matrix = {
                {0,1,0},
                {0,0,1},
                {0,0,0}
        };
        assertFalse(DetectACycleInDirectedGraph.findCycle(matrix));
    }

    @org.junit.jupiter.api.Test
    public void testSelfLoop() {
        int[][] matrix = {
                {1,0,0},
                {0,0,0},
                {0,0,0}
        };
        assertTrue(DetectACycleInDirectedGraph.findCycle(matrix));
    }

    @org.junit.jupiter.api.Test
    public void testDisconnectedGraphNoCycle() {
        int[][] matrix = {
                {0,0,0},
                {0,0,0},
                {0,1,0}
        };
        assertFalse(DetectACycleInDirectedGraph.findCycle(matrix));
    }

    @org.junit.jupiter.api.Test
    public void testDisconnectedGraphWithCycle() {
        int[][] matrix = {
                {0,0,0},
                {0,0,1},
                {0,1,0}
        };
        assertTrue(DetectACycleInDirectedGraph.findCycle(matrix));
    }


}
