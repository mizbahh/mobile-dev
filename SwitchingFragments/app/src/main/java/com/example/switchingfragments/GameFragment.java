package com.example.switchingfragments;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

public class GameFragment extends Fragment
{
    private TicTacToeGame game;
    private TextView tvTurn;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.fragment_game, container, false);

        game = new TicTacToeGame();
        tvTurn = view.findViewById(R.id.tv_turn);
        GridLayout grid = view.findViewById(R.id.grid);

        int height = (int) (90 * getResources().getDisplayMetrics().density);
        int margin = (int) (4 * getResources().getDisplayMetrics().density);

        for (int i = 1; i <= 9; i++)
        {
            final int tile = i;
            Button button = new Button(requireContext());
            button.setTextSize(32);
            button.setTextColor(ContextCompat.getColor(requireContext(), R.color.text));
            button.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(requireContext(), R.color.pink)));

            GridLayout.LayoutParams lp = new GridLayout.LayoutParams(
                    GridLayout.spec(GridLayout.UNDEFINED),
                    GridLayout.spec(GridLayout.UNDEFINED, 1f));
            lp.width = 0;
            lp.height = height;
            lp.setMargins(margin, margin, margin, margin);
            button.setLayoutParams(lp);

            button.setOnClickListener(v -> onTileClicked(tile, (Button) v));
            grid.addView(button);
        }

        updateTurnLabel();
        return view;
    }

    private void onTileClicked(int tile, Button button)
    {
        int row = (tile - 1) / 3;
        int col = (tile - 1) % 3;

        if (game.getTiles()[row][col] != 0)
            return;

        game.setToken(tile, button);

        if (game.checkForWinner())
        {
            int winner = game.getWinnerNumber();
            HistoryStorage.saveResult(requireContext(), winner == 1 ? "P1" : "P2");
            ((MainActivity) requireActivity())
                    .showResults("Player " + winner + " wins!");
        }
        else if (game.getTurnCount() == 9)
        {
            HistoryStorage.saveResult(requireContext(), "TIE");
            ((MainActivity) requireActivity()).showResults("It's a tie!");
        }
        else
        {
            updateTurnLabel();
        }
    }

    private void updateTurnLabel()
    {
        tvTurn.setText("It is Player " + game.getPlayerTurn() + "'s Turn!");
    }
}