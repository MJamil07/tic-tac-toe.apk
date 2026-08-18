package com.learning.tictactoe;

import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button b1 , b2 , b3 , b4 , b5 , b6 , b7 , b8 , b9 , restart;
    private int player = 0;
    private String mark = "X";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.button);
        b2 = findViewById(R.id.button2);
        b3 = findViewById(R.id.button3);
        b4 = findViewById(R.id.button4);
        b5 = findViewById(R.id.button5);
        b6 = findViewById(R.id.button6);
        b7 = findViewById(R.id.button7);
        b8 = findViewById(R.id.button8);
        b9 = findViewById(R.id.button9);
        restart = findViewById(R.id.restart);
        // 0 % 2 == 0 :: 1 % 2 == 1
        player = (player % 2 == 0) ? 0 : 1;
        // 0 == 'X' :: 1 == 'O'
        mark = (player == 0) ? "X" : "O";

        restart.setOnClickListener(view -> {
            setClear();
        });

        b1.setOnClickListener(view -> {
           setTicTacToe(b1);
        });
        b2.setOnClickListener(view -> {
            setTicTacToe(b2);
        });
        b3.setOnClickListener(view -> {
            setTicTacToe(b3);
        });
        b4.setOnClickListener(view -> {
            setTicTacToe(b4);
        });
        b5.setOnClickListener(view -> {
            setTicTacToe(b5);
        });
        b6.setOnClickListener(view -> {
            setTicTacToe(b6);
        });
        b7.setOnClickListener(view -> {
            setTicTacToe(b7);
        });
        b8.setOnClickListener(view -> {
           setTicTacToe(b8);
        });

        b9.setOnClickListener(view -> {
            setTicTacToe(b9);
        });
    }

    public void setTicTacToe(Button button) {
        if (button.getText().toString().isEmpty()) {
            button.setText(mark);
            ++player;

            if(isCheckWin(mark)) {
//                setClear();
                player--;
                return;
            }
            // 0 % 2 == 0 :: 1 % 2 == 1
            player = (player % 2 == 0) ? 0 : 1;
            // 0 == 'X' :: 1 == 'O'
            mark = (player == 0) ? "X" : "O";
        }
    }

    public boolean isCheckWin(String m) {

        String bx1 = b1.getText().toString();
        String bx2 = b2.getText().toString();
        String bx3 = b3.getText().toString();
        String bx4 = b4.getText().toString();
        String bx5 = b5.getText().toString();
        String bx6 = b6.getText().toString();
        String bx7 = b7.getText().toString();
        String bx8 = b8.getText().toString();
        String bx9 = b9.getText().toString();

        if (bx1.equals(mark) && bx2.equals(mark) && bx3.equals(mark)) {
            setBackground(b1 , b2 , b3);
            return  true;
        }
        if (bx4.equals(mark) && bx5.equals(mark) && bx6.equals(mark)) {
            setBackground(b4 , b5 , b6);
            return  true;
        }
        if (bx7.equals(mark) && bx8.equals(mark) && bx9.equals(mark)) {
            setBackground(b7 , b8 , b9);
            return  true;
        }
        if (bx1.equals(mark) && bx4.equals(mark) && bx7.equals(mark)) {
            setBackground(b1 , b4 , b7);
            return  true;
        }

        if (bx2.equals(mark) && bx5.equals(mark) && bx8.equals(mark)) {
            setBackground(b2 , b5 , b8);
            return  true;
        }

        if (bx3.equals(mark) && bx6.equals(mark) && bx9.equals(mark)) {
            setBackground(b3 , b6 , b9);
            return  true;
        }

        if (bx1.equals(mark) && bx5.equals(mark) && bx9.equals(mark)) {
            setBackground(b5 , b9 , b1);
            return  true;
        }

        if (bx3.equals(mark) && bx5.equals(mark) && bx7.equals(mark)) {
            setBackground(b3 , b5 , b7);
            return  true;
        }

        return  false;
    }

    public void setBackground(Button b1 , Button b2 , Button b3) {
        b1.setTextColor(Color.parseColor("#FF0DBC39"));
        b2.setTextColor(Color.parseColor("#FF0DBC39"));
        b3.setTextColor(Color.parseColor("#FF0DBC39"));

    }

    public void setClear() {
        b1.setText("");
        b2.setText("");
        b3.setText("");
        b4.setText("");
        b5.setText("");
        b6.setText("");
        b7.setText("");
        b8.setText("");
        b9.setText("");

//        b1.setBackgroundColor(Color.parseColor("#ffffff"));
//        b2.setBackgroundColor(Color.parseColor("#ffffff"));
//        b3.setBackgroundColor(Color.parseColor("#ffffff"));
//        b4.setBackgroundColor(Color.parseColor("#ffffff"));
//        b5.setBackgroundColor(Color.parseColor("#ffffff"));
//        b6.setBackgroundColor(Color.parseColor("#ffffff"));
//        b7.setBackgroundColor(Color.parseColor("#ffffff"));
//        b8.setBackgroundColor(Color.parseColor("#ffffff"));
//        b9.setBackgroundColor(Color.parseColor("#ffffff"));

    }
}