package com.example.switchingfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ResultFragment extends Fragment
{
    private static final String ARG_MESSAGE = "message";

    public static ResultFragment newInstance(String message)
    {
        ResultFragment fragment = new ResultFragment();
        Bundle args = new Bundle();
        args.putString(ARG_MESSAGE, message);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.fragment_result, container, false);
        TextView tv = view.findViewById(R.id.tv_result);
        if (getArguments() != null)
            tv.setText(getArguments().getString(ARG_MESSAGE));
        return view;
    }
}