package com.lipika.tictactoe;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final String[] board = new String[9];
    private final Button[] cells = new Button[9];
    private TextView status;
    private boolean xTurn = true;
    private boolean gameOver = false;
    private int moves = 0;
    private final int ink = Color.rgb(24, 34, 54);
    private final int blue = Color.rgb(57, 110, 255);
    private final int coral = Color.rgb(242, 105, 92);

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(246, 248, 252));
        getWindow().setNavigationBarColor(Color.rgb(246, 248, 252));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(dp(24), dp(36), dp(24), dp(24));
        page.setBackgroundColor(Color.rgb(246, 248, 252));

        TextView title = new TextView(this);
        title.setText("TIC TAC TOE");
        title.setTextColor(ink);
        title.setTextSize(30);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        page.addView(title, new LinearLayout.LayoutParams(-1, dp(56)));

        TextView subtitle = new TextView(this);
        subtitle.setText("A little game of Xs and Os");
        subtitle.setTextColor(Color.rgb(112, 123, 143));
        subtitle.setTextSize(15);
        subtitle.setGravity(Gravity.CENTER);
        page.addView(subtitle, new LinearLayout.LayoutParams(-1, dp(34)));

        status = new TextView(this);
        status.setText("X's turn");
        status.setTextColor(blue);
        status.setTextSize(19);
        status.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(-1, dp(64));
        statusParams.topMargin = dp(18);
        page.addView(status, statusParams);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(3);
        grid.setRowCount(3);
        LinearLayout.LayoutParams gridParams = new LinearLayout.LayoutParams(-1, 0, 1f);
        gridParams.topMargin = dp(12);
        gridParams.bottomMargin = dp(24);
        page.addView(grid, gridParams);

        for (int i = 0; i < 9; i++) {
            final int index = i;
            Button cell = new Button(this);
            cells[i] = cell;
            cell.setText("");
            cell.setTextSize(42);
            cell.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            cell.setAllCaps(false);
            cell.setIncludeFontPadding(false);
            cell.setPadding(0, 0, 0, 0);
            cell.setBackground(roundRect(Color.WHITE, dp(20)));
            GridLayout.LayoutParams p = new GridLayout.LayoutParams();
            p.width = 0; p.height = 0; p.columnSpec = GridLayout.spec(i % 3, 1f);
            p.rowSpec = GridLayout.spec(i / 3, 1f);
            p.setMargins(dp(5), dp(5), dp(5), dp(5));
            grid.addView(cell, p);
            cell.setOnClickListener(v -> play(index));
        }

        Button reset = new Button(this);
        reset.setText("New game");
        reset.setTextSize(16);
        reset.setTextColor(Color.WHITE);
        reset.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        reset.setAllCaps(false);
        reset.setBackground(roundRect(blue, dp(16)));
        page.addView(reset, new LinearLayout.LayoutParams(-1, dp(56)));
        reset.setOnClickListener(v -> resetGame());
        setContentView(page);
    }

    private void play(int i) {
        if (gameOver || board[i] != null) return;
        String mark = xTurn ? "X" : "O";
        board[i] = mark; moves++;
        cells[i].setText(mark);
        cells[i].setTextColor(mark.equals("X") ? blue : coral);
        if (hasWon(mark)) {
            status.setText(mark + " wins!"); status.setTextColor(mark.equals("X") ? blue : coral);
            gameOver = true;
        } else if (moves == 9) {
            status.setText("It's a draw!"); status.setTextColor(ink); gameOver = true;
        } else {
            xTurn = !xTurn;
            status.setText((xTurn ? "X" : "O") + "'s turn");
            status.setTextColor(xTurn ? blue : coral);
        }
    }

    private boolean hasWon(String m) {
        int[][] lines = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
        for (int[] line : lines) if (m.equals(board[line[0]]) && m.equals(board[line[1]]) && m.equals(board[line[2]])) return true;
        return false;
    }

    private void resetGame() {
        for (int i = 0; i < 9; i++) { board[i] = null; cells[i].setText(""); }
        xTurn = true; gameOver = false; moves = 0;
        status.setText("X's turn"); status.setTextColor(blue);
    }

    private GradientDrawable roundRect(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private int dp(int value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }
}
