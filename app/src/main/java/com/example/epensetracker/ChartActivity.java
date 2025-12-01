package com.example.epensetracker;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chart);

        PieChartView pieChart = findViewById(R.id.pieChart);
        ImageView btnBack = findViewById(R.id.btnBack);
        DatabaseHelper db = new DatabaseHelper(this);

        btnBack.setOnClickListener(v -> finish());

        List<Expense> expenses = db.getAllExpenses();
        Map<String, Double> data = new HashMap<>();

        for (Expense e : expenses) {
            String cat = e.getCategory();
            if (cat == null) cat = "Other";
            data.put(cat, data.getOrDefault(cat, 0.0) + e.getAmount());
        }

        pieChart.setData(data);
    }
}
