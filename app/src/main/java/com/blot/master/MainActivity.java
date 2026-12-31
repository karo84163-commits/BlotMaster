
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
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 20, 20, 20);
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
        spinner.setAdapter(new ArrayAdapter<String>(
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
                    int position,
                    long id) {
                    trump = suits[position];
                }
            }
        );

        addTitle("ТВОИ КАРТЫ");

        for (int i = 0; i < 4; i++) {
            Spinner card = new Spinner(this);
            card.setAdapter(new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                ranks
            ));
            root.addView(card);
        }

        Button analyze = new Button(this);
        analyze.setText("АНАЛИЗИРОВАТЬ");
        root.addView(analyze);

        result = new TextView(this);
        result.setTextColor(Color.WHITE);
        result.setTextSize(20);
        result.setPadding(10, 25, 10, 25);
        root.addView(result);

        analyze.setOnClickListener(v -> {
            result.setText(
                "Козырь: " + trump +
                "\nВыбери все карты и введи карты соперников для полного анализа."
            );
        });
    }

    void addTitle(String text) {
        TextView title = new TextView(this);
        title.setText(text);
        title.setTextColor(gold);
        title.setTextSize(18);
        title.setPadding(0, 25, 0, 10);
        root.addView(title);
    }
}
