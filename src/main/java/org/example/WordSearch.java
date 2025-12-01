package org.example;

public class WordSearch {
    public static boolean helper(char[][] board, StringBuilder answer, String word, int i, int j, boolean visited[][]) {



        if (answer.length() > word.length()) {
            return false;
        }
        if (answer.length() == word.length() && answer.toString().contentEquals(word)) {
            return true;
        }

        int[] rowNumbers = {-1, +1, 0, 0};
        int[] colNumbers = {0, 0, -1, +1};
        for (int repeat = 0; repeat < 4; repeat++) {
            int dRow = i + rowNumbers[repeat];
            int dCol = j + colNumbers[repeat];
            if (dRow >= 0 && dRow < board.length && dCol >= 0 && dCol < board[0].length && !visited[dRow][dCol]) {
                visited[dRow][dCol] = true;
                answer.append(board[dRow][dCol]);
                if (helper(board, answer, word, dRow, dCol, visited))
                    return true;
                visited[dRow][dCol] = false;
                answer.deleteCharAt(answer.length() - 1);
            }
        }
        return false;
    }

    public static boolean exist(char[][] board, String word) {

        if (board == null || board.length == 0 || board[0].length == 0) {
            return false;
        }

        if (word.length() > board.length * board[0].length){
            return false;
        }

        boolean visited[][] = new boolean[board.length][board[0].length];
        StringBuilder answer = new StringBuilder();
        for (int outerIndex = 0; outerIndex < board.length; outerIndex++) {
            for (int innerIndex = 0; innerIndex < board[0].length; innerIndex++) {

                if (board[outerIndex][innerIndex] == word.charAt(0)) {
                    visited[outerIndex][innerIndex] = true;
                    answer.append(board[outerIndex][innerIndex]);
                    if (helper(board, answer, word, outerIndex, innerIndex, visited)) {
                        return true;
                    }
                    visited[outerIndex][innerIndex] = false;
                    answer.deleteCharAt(answer.length() - 1);
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };

        String word = "ABCCED";


        boolean result = exist(board, word);

        System.out.println(result);
    }

}