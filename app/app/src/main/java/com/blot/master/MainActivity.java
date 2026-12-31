package com.blot.master;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.view.ViewGroup;

public class MainActivity extends Activity {

    LinearLayout root;
    TextView result;
    String trump = "♠";
    int gold = Color.rgb(230, 190, 75);

    String[] suits = {"♠", "♥", "♣", "♦"};
    String[] ranks = {"7", "8", "9", "10", "J", "Q", "K", "A"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(16, 20, 16, 16);
        root.setBackgroundColor(Color.rgb(17, 19, 27));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("BLOT MASTER");
        title.setTextColor(gold);
        title.setTextSize(30);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView sub = new TextView(this);
        sub.setText("ARMENIAN BLOT ANALYZER");
        sub.setTextColor(Color.LTGRAY);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub);

        addTitle("ВЫБЕРИ КОЗЫРЬ");

        Spinner spinner = new Spinner(this);
        spinner.setAdapter(new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            suits
        ));
        root.addView(spinner);

        spinner.setOnItemSelectedListener(
            new android.widget.AdapterView.OnItemSelectedListener() {
                public void onNothingSelected(
                    android.widget.AdapterView<?> p) {}

                public void onItemSelected(
                    android.widget.AdapterView<?> p,
                    android.view.View v,
                    int position, long id) {
                    trump = suits[position];
                }
            }
        );

        addTitle("ТВОИ КАРТЫ");

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);
        root.addView(grid);

        for (String suit : suits) {
            for (String rank : ranks) {
                Button card = new Button(this);
                card.setText(rank + suit);
                card.setTextSize(16);

                card.setOnClickListener(v -> {
                    card.setSelected(!card.isSelected());
                    card.setAlpha(card.isSelected() ? 0.45f : 1f);
                });

                grid.addView(card,
                    new ViewGroup.LayoutParams(
                        -1, 75
                    )
                );
            }
        }

        Button analyze = new Button(this);
        analyze.setText("АНАЛИЗ КАРТ");
        root.addView(analyze);

        result = new TextView(this);
        result.setTextColor(gold);
        result.setTextSize(18);
        result.setPadding(8, 20, 8, 20);
        root.addView(result);

        analyze.setOnClickListener(v -> {
            int count = 0;

            for (int i = 0; i < grid.getChildCount(); i++) {
                if (grid.getChildAt(i).isSelected()) {
                    count++;
                }
            }

            result.setText(
                "Выбрано карт: " + count +
                "\nКозырь: " + trump +
                "\n" + (count == 8
                    ? "8 карт выбраны. Можно анализировать."
                    : "Выбери ровно 8 карт.")
            );
        });
    }

    void addTitle(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextColor(gold);
        t.setTextSize(20);
        t.setPadding(0, 25, 0, 12);
        root.addView(t);
    }
}
