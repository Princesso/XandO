package com.example.israel.mylocapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.israel.mylocapp.model.AppUtil;
import com.example.israel.mylocapp.model.Game;
import com.example.israel.mylocapp.model.GameHandler;

public class MainActivity extends AppCompatActivity {

    public static final String LOG_HANDLE = "XandO";

    TextView firstRowFirstColumn, firstRowSecondColumn, firstRowThirdColumn;
    TextView secondRowFirstColumn, secondRowSecondColumn, secondRowThirdColumn;
    TextView thirdRowFirstColumn, thirdRowSecondColumn, thirdRowThirdColumn;
    TextView playerIndicator;

    Button resetButton;
    TextView displayProgress;

    private GameHandler gameHandler;

    private void loadWidgets() {
        firstRowFirstColumn = findViewById(R.id.first_row_first_column);
        firstRowSecondColumn = findViewById(R.id.first_row_second_column);
        firstRowThirdColumn = findViewById(R.id.first_row_third_column);
        secondRowFirstColumn = findViewById(R.id.second_row_first_column);
        secondRowSecondColumn = findViewById(R.id.second_row_second_column);
        secondRowThirdColumn = findViewById(R.id.second_row_third_column);
        thirdRowFirstColumn = findViewById(R.id.third_row_first_column);
        thirdRowSecondColumn = findViewById(R.id.third_row_second_column);
        thirdRowThirdColumn = findViewById(R.id.third_row_third_column);
        resetButton = findViewById(R.id.reset_button);
        displayProgress = findViewById(R.id.display_progress);
        playerIndicator = findViewById(R.id.player_indicator);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AppUtil.log("loading widgets");
        loadWidgets();
        startGame();
    }

    private void startGame() {
        gameHandler = new GameHandler(Game.builder()
                .withSquare1(firstRowFirstColumn)
                .withSquare2(firstRowSecondColumn)
                .withSquare3(firstRowThirdColumn)
                .withSquare4(secondRowFirstColumn)
                .withSquare5(secondRowSecondColumn)
                .withSquare6(secondRowThirdColumn)
                .withSquare7(thirdRowFirstColumn)
                .withSquare8(thirdRowSecondColumn)
                .withSquare9(thirdRowThirdColumn)
                .withPlayerIndicator(playerIndicator)
                .withContext(this)
                .build());

        AppUtil.log("about to start game");
        gameHandler.resetGame();
        AppUtil.log("game has started");

        resetButton.setOnClickListener(v -> gameHandler.resetGame());
    }
}
