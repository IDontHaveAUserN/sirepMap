package com.example.sirep.Adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.sirep.R;

import java.util.List;

public class CustomDropdownAdapter extends ArrayAdapter<String> {
    public CustomDropdownAdapter(@NonNull Context context, @NonNull List<String> items) {
        super(context, R.layout.custom_dropdown_item, items);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = super.getView(position, convertView, parent);
        TextView textView = view.findViewById(android.R.id.text1);
        setupTextView(textView);
        return view;
    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = super.getDropDownView(position, convertView, parent);
        TextView textView = view.findViewById(android.R.id.text1);
        setupTextView(textView);

        // Optional: Alternate background colors for dropdown items
        if (position % 2 == 0) {
            view.setBackgroundColor(getContext().getColor(R.color.light_sand));
        } else {
            view.setBackgroundColor(getContext().getColor(android.R.color.white));
        }

        return view;
    }

    private void setupTextView(TextView textView) {
        textView.setTextColor(getContext().getColor(R.color.green));
        textView.setPadding(
                getContext().getResources().getDimensionPixelSize(R.dimen.dropdown_padding),
                getContext().getResources().getDimensionPixelSize(R.dimen.dropdown_padding),
                getContext().getResources().getDimensionPixelSize(R.dimen.dropdown_padding),
                getContext().getResources().getDimensionPixelSize(R.dimen.dropdown_padding)
        );
    }
}
