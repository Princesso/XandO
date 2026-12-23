package com.example.israel.mylocapp.model;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class GameHandlerTest {

    private static final String[] WINNING_LINES = {
            "012", "345", "678",
            "048", "246",
            "036", "147", "258"
    };

    @Test
    public void hasPlayerWonDetectsAllEightWinningLinesForPlayerOne() {
        for (String line : WINNING_LINES) {
            Map<String, String> board = new HashMap<>();
            for (int i = 0; i < line.length(); i++) {
                board.put(String.valueOf(line.charAt(i)), GameHandler.PLAYER_ONE_KEY);
            }
            assertTrue("Expected X win for line " + line,
                    GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));
            assertFalse("Did not expect O win for line " + line,
                    GameHandler.hasPlayerWon(board, GameHandler.PLAYER_TWO_KEY));
        }
    }

    @Test
    public void hasPlayerWonDetectsAllEightWinningLinesForPlayerTwo() {
        for (String line : WINNING_LINES) {
            Map<String, String> board = new HashMap<>();
            for (int i = 0; i < line.length(); i++) {
                board.put(String.valueOf(line.charAt(i)), GameHandler.PLAYER_TWO_KEY);
            }
            assertTrue("Expected O win for line " + line,
                    GameHandler.hasPlayerWon(board, GameHandler.PLAYER_TWO_KEY));
            assertFalse("Did not expect X win for line " + line,
                    GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));
        }
    }

    @Test
    public void hasPlayerWonReturnsFalseWithFewerThanThreeMoves() {
        Map<String, String> board = new HashMap<>();
        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));

        board.put("0", GameHandler.PLAYER_ONE_KEY);
        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));

        board.put("1", GameHandler.PLAYER_ONE_KEY);
        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));
    }

    @Test
    public void hasPlayerWonReturnsFalseForNonWinningBoard() {
        Map<String, String> board = new HashMap<>();
        board.put("0", GameHandler.PLAYER_ONE_KEY);
        board.put("2", GameHandler.PLAYER_ONE_KEY);
        board.put("7", GameHandler.PLAYER_ONE_KEY);
        board.put("1", GameHandler.PLAYER_TWO_KEY);
        board.put("4", GameHandler.PLAYER_TWO_KEY);

        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));
        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_TWO_KEY));
    }

    @Test
    public void hasPlayerWonHandlesNullInputsSafely() {
        assertFalse(GameHandler.hasPlayerWon(null, GameHandler.PLAYER_ONE_KEY));
        assertFalse(GameHandler.hasPlayerWon(new HashMap<>(), null));
    }

    @Test
    public void hasPlayerWonIsCaseInsensitive() {
        Map<String, String> board = new HashMap<>();
        board.put("0", "x");
        board.put("4", "x");
        board.put("8", "x");

        assertTrue(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));
    }

    @Test
    public void hasPlayerWonDetectsNinthMoveWinAndNotDraw() {
        // Board:
        // X O X
        // O X O
        // O X X  (X wins on diagonal 0-4-8 on the 9th move)
        Map<String, String> board = new HashMap<>();
        board.put("0", "X");
        board.put("1", "O");
        board.put("2", "X");
        board.put("3", "O");
        board.put("4", "X");
        board.put("5", "O");
        board.put("6", "O");
        board.put("7", "X");
        board.put("8", "X");

        assertTrue(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));
        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_TWO_KEY));
        assertFalse(GameHandler.isDraw(board));
    }

    @Test
    public void isDrawReturnsTrueForFullBoardWithoutWinner() {
        // Board:
        // X O X
        // X O O
        // O X X
        Map<String, String> board = new HashMap<>();
        board.put("0", "X");
        board.put("1", "O");
        board.put("2", "X");
        board.put("3", "X");
        board.put("4", "O");
        board.put("5", "O");
        board.put("6", "O");
        board.put("7", "X");
        board.put("8", "X");

        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_ONE_KEY));
        assertFalse(GameHandler.hasPlayerWon(board, GameHandler.PLAYER_TWO_KEY));
        assertTrue(GameHandler.isDraw(board));
    }

    @Test
    public void isDrawReturnsFalseForIncompleteOrNullBoard() {
        assertFalse(GameHandler.isDraw(null));

        Map<String, String> board = new HashMap<>();
        board.put("0", "X");
        board.put("1", "O");
        assertFalse(GameHandler.isDraw(board));
    }
}
