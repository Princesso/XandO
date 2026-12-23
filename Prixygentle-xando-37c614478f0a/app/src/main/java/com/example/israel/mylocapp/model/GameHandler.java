package com.example.israel.mylocapp.model;

import android.widget.TextView;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author .: Chukwudum Ekwueme
 * @email ..: chidumekwueme@gmail.com, chukwudum.ekwueme@cwlgroup.com
 * @created : 7/27/17 4:34 PM
 */
public class GameHandler {

    static final String PLAYER_1_HANDLE = "Player 1";
    static final String PLAYER_2_HANDLE = "Player 2";
    static final int NUMBER_POSSIBLE_PLAYS = 9;
    static final String PLAYER_ONE_KEY = "X";
    static final String PLAYER_TWO_KEY = "O";

    static final List<String> WINNING_COMBINATIONS = Collections.unmodifiableList(Arrays.asList(
            "012",
            "345",
            "678",
            "048",
            "246",
            "036",
            "147",
            "258"
    ));

    private final Game game;
    private final AppUtil appUtil;

    private boolean isPlayer1Turn;
    private HashMap<String, String> plays;

    public GameHandler(Game game) {
        this.appUtil = new AppUtil(game.getContext());
        this.game = game;
        this.plays = new HashMap<>();
    }

    public void resetGame() {
        plays = new HashMap<>();
        isPlayer1Turn = true;
        updateTurnIndicator();
        setUpGameTileOnClickListeners();
    }

    public boolean hasPlayerWon() {
        String playerKey = isPlayer1Turn ? PLAYER_ONE_KEY : PLAYER_TWO_KEY;
        return hasPlayerWon(plays, playerKey);
    }

    public static boolean hasPlayerWon(Map<String, String> boardPlays, String playerKey) {
        if (boardPlays == null || playerKey == null) {
            return false;
        }

        StringBuilder allPlayersPlayedTileIndex = new StringBuilder();
        for (Map.Entry<String, String> entry : boardPlays.entrySet()) {
            if (playerKey.equalsIgnoreCase(entry.getValue())) {
                allPlayersPlayedTileIndex.append(entry.getKey());
            }
        }

        String playedTiles = allPlayersPlayedTileIndex.toString();
        AppUtil.log("players plays" + playedTiles);
        if (playedTiles.length() < 3) {
            AppUtil.log("nice one, you need to play at least three times to win");
            return false;
        }

        for (String winningCombination : WINNING_COMBINATIONS) {
            int numberGottenRight = 0;
            for (int i = 0; i < playedTiles.length(); i++) {
                char playedIndex = playedTiles.charAt(i);
                if (winningCombination.indexOf(playedIndex) >= 0) {
                    numberGottenRight++;
                    if (numberGottenRight == 3) {
                        AppUtil.log("hooray player won");
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static boolean isDraw(Map<String, String> boardPlays) {
        if (boardPlays == null || boardPlays.size() < NUMBER_POSSIBLE_PLAYS) {
            return false;
        }
        return !hasPlayerWon(boardPlays, PLAYER_ONE_KEY)
                && !hasPlayerWon(boardPlays, PLAYER_TWO_KEY);
    }

    private void setUpGameTileOnClickListeners() {
        for (final String key : game.getGameSquaresHashMap().keySet()) {
            final TextView tile = game.getGameSquaresHashMap().get(key);
            if (tile == null) {
                continue;
            }

            tile.setText("");
            tile.setOnClickListener(v -> {
                if (plays.containsKey(key)) {
                    appUtil.showMessage("Tile already selected");
                    return;
                }

                if (plays.size() < NUMBER_POSSIBLE_PLAYS) {
                    String play = isPlayer1Turn ? PLAYER_ONE_KEY : PLAYER_TWO_KEY;
                    tile.setText(play);
                    plays.put(key, play);

                    if (hasPlayerWon()) {
                        String playerWhoWon = isPlayer1Turn ? PLAYER_1_HANDLE : PLAYER_2_HANDLE;
                        appUtil.showMessage(playerWhoWon + " has won, Hurray");
                        resetGame();
                    } else if (plays.size() == NUMBER_POSSIBLE_PLAYS) {
                        appUtil.showMessage("Game has ended, nobody won");
                    } else {
                        changeTurn();
                    }
                } else {
                    appUtil.showMessage("Game has ended, nobody won");
                }
            });
        }
    }

    private void changeTurn() {
        isPlayer1Turn = !isPlayer1Turn;
        updateTurnIndicator();
    }

    private void updateTurnIndicator() {
        if (isPlayer1Turn) {
            game.getPlayerIndicator().setText(PLAYER_1_HANDLE);
        } else {
            game.getPlayerIndicator().setText(PLAYER_2_HANDLE);
        }
    }
}
