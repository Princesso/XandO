package com.example.israel.mylocapp.model;

import org.junit.Test;

import java.util.HashMap;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class GameTest {

    @Test
    public void builderInitializesEmptySquareMapByDefault() {
        Game game = Game.builder().build();

        assertNotNull(game.getGameSquaresHashMap());
        assertTrue(game.getGameSquaresHashMap().isEmpty());
        assertNull(game.getContext());
        assertNull(game.getPlayerIndicator());
    }

    @Test
    public void builderMapsAllNineSquaresToExpectedKeys() {
        Game game = Game.builder()
                .withSquare1(null)
                .withSquare2(null)
                .withSquare3(null)
                .withSquare4(null)
                .withSquare5(null)
                .withSquare6(null)
                .withSquare7(null)
                .withSquare8(null)
                .withSquare9(null)
                .withPlayerIndicator(null)
                .withContext(null)
                .build();

        assertEquals(9, game.getGameSquaresHashMap().size());
        for (int i = 0; i < 9; i++) {
            assertTrue("Missing key " + i, game.getGameSquaresHashMap().containsKey(String.valueOf(i)));
        }
    }

    @Test
    public void lombokDataEqualityWorks() {
        Game first = new Game();
        first.setGameSquaresHashMap(new HashMap<>());

        Game second = new Game();
        second.setGameSquaresHashMap(new HashMap<>());

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}
