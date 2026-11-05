package com.example.switchingfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HistoryFragment extends Fragment
{
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        int[] counts = HistoryStorage.getCounts(requireContext());

        TextView p1 = view.findViewById(R.id.tv_p1_wins);
        TextView p2 = view.findViewById(R.id.tv_p2_wins);
        TextView ties = view.findViewById(R.id.tv_ties);

        p1.setText("Player 1 Wins: " + counts[0]);
        p2.setText("Player 2 Wins: " + counts[1]);
        ties.setText("Ties: " + counts[2]);

        return view;
    }
}