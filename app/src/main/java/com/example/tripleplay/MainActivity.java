package com.example.tripleplay;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button button00, button01, button02;
    private Button button10, button11, button12;
    private Button button20, button21, button22;
    private Button resetButton;
    private Button backButton;
    private TextView statusTextView;
    private TextView scoreTextView;

    private boolean playerXTurn = true;
    private int roundCount = 0;
    private int scoreX = 0;
    private int scoreO = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), new androidx.core.view.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            }
        });

        statusTextView = findViewById(R.id.statusTextView);
        scoreTextView = findViewById(R.id.scoreTextView);
        resetButton = findViewById(R.id.resetButton);
        backButton = findViewById(R.id.backButton);

        button00 = findViewById(R.id.button00);
        button01 = findViewById(R.id.button01);
        button02 = findViewById(R.id.button02);
        button10 = findViewById(R.id.button10);
        button11 = findViewById(R.id.button11);
        button12 = findViewById(R.id.button12);
        button20 = findViewById(R.id.button20);
        button21 = findViewById(R.id.button21);
        button22 = findViewById(R.id.button22);

        button00.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button00);
            }
        });
        button01.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button01);
            }
        });
        button02.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button02);
            }
        });
        button10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button10);
            }
        });
        button11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button11);
            }
        });
        button12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button12);
            }
        });
        button20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button20);
            }
        });
        button21.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button21);
            }
        });
        button22.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onButtonClick(button22);
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGame();
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void onButtonClick(Button button) {
        if (!button.getText().toString().equals("")) {
            return;
        }

        if (playerXTurn) {
            button.setText("X");
            button.setTextColor(0xFF000000); // black
        } else {
            button.setText("O");
            button.setTextColor(0xFFFFFFFF); // white
        }

        roundCount++;

        if (checkForWin()) {
            if (playerXTurn) {
                statusTextView.setText("Player X Wins!");
                scoreX++;
            } else {
                statusTextView.setText("Player O Wins!");
                scoreO++;
            }
            updateScore();
            disableAllButtons();
        } else if (roundCount == 9) {
            statusTextView.setText("It's a Draw!");
        } else {
            playerXTurn = !playerXTurn;
            if (playerXTurn) {
                statusTextView.setText("Player X's Turn");
            } else {
                statusTextView.setText("Player O's Turn");
            }
        }
    }

    private void updateScore() {
        scoreTextView.setText("X: " + scoreX + "    O: " + scoreO);
    }

    private boolean checkForWin() {
        String b00 = button00.getText().toString();
        String b01 = button01.getText().toString();
        String b02 = button02.getText().toString();
        String b10 = button10.getText().toString();
        String b11 = button11.getText().toString();
        String b12 = button12.getText().toString();
        String b20 = button20.getText().toString();
        String b21 = button21.getText().toString();
        String b22 = button22.getText().toString();

        if (b00.equals(b01) && b00.equals(b02) && !b00.equals("")) return true;
        if (b10.equals(b11) && b10.equals(b12) && !b10.equals("")) return true;
        if (b20.equals(b21) && b20.equals(b22) && !b20.equals("")) return true;

        if (b00.equals(b10) && b00.equals(b20) && !b00.equals("")) return true;
        if (b01.equals(b11) && b01.equals(b21) && !b01.equals("")) return true;
        if (b02.equals(b12) && b02.equals(b22) && !b02.equals("")) return true;

        if (b00.equals(b11) && b00.equals(b22) && !b00.equals("")) return true;
        if (b02.equals(b11) && b02.equals(b20) && !b02.equals("")) return true;

        return false;
    }

    private void disableAllButtons() {
        button00.setEnabled(false);
        button01.setEnabled(false);
        button02.setEnabled(false);
        button10.setEnabled(false);
        button11.setEnabled(false);
        button12.setEnabled(false);
        button20.setEnabled(false);
        button21.setEnabled(false);
        button22.setEnabled(false);
    }

    private void resetGame() {
        button00.setText("");
        button01.setText("");
        button02.setText("");
        button10.setText("");
        button11.setText("");
        button12.setText("");
        button20.setText("");
        button21.setText("");
        button22.setText("");

        button00.setTextColor(0xFF000000);
        button01.setTextColor(0xFF000000);
        button02.setTextColor(0xFF000000);
        button10.setTextColor(0xFF000000);
        button11.setTextColor(0xFF000000);
        button12.setTextColor(0xFF000000);
        button20.setTextColor(0xFF000000);
        button21.setTextColor(0xFF000000);
        button22.setTextColor(0xFF000000);

        button00.setEnabled(true);
        button01.setEnabled(true);
        button02.setEnabled(true);
        button10.setEnabled(true);
        button11.setEnabled(true);
        button12.setEnabled(true);
        button20.setEnabled(true);
        button21.setEnabled(true);
        button22.setEnabled(true);

        roundCount = 0;
        playerXTurn = true;
        statusTextView.setText("Player X's Turn");
    }
}