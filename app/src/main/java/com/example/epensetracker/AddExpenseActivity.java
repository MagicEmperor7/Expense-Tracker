package com.example.epensetracker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddExpenseActivity extends AppCompatActivity {

    private int expenseId = -1;
    private DatabaseHelper db;
    private java.util.Calendar calendar;
    private java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        EditText etTitle = findViewById(R.id.etTitle);
        EditText etAmount = findViewById(R.id.etAmount);
        EditText etDate = findViewById(R.id.etDate);
        android.widget.Spinner spinnerCategory = findViewById(R.id.spinnerCategory);
        android.widget.RadioGroup radioGroupType = findViewById(R.id.radioGroupType);
        android.widget.RadioButton rbExpense = findViewById(R.id.rbExpense);
        android.widget.RadioButton rbIncome = findViewById(R.id.rbIncome);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnCancel = findViewById(R.id.btnCancel);
        db = new DatabaseHelper(this);
        calendar = java.util.Calendar.getInstance();

        btnCancel.setOnClickListener(v -> finish());


        String[] categories = {"Food", "Transport", "Bills", "Entertainment", "Shopping", "Health", "Salary", "Business", "Gift", "Other"};
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(adapter);


        if (getIntent().hasExtra("id")) {
            expenseId = getIntent().getIntExtra("id", -1);
            etTitle.setText(getIntent().getStringExtra("title"));
            etAmount.setText(String.valueOf(getIntent().getDoubleExtra("amount", 0)));
            
            String dateStr = getIntent().getStringExtra("date");
            etDate.setText(dateStr);
            
            if (dateStr != null && !dateStr.isEmpty()) {
                try {
                    calendar.setTime(dateFormat.parse(dateStr));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            String cat = getIntent().getStringExtra("category");
            if (cat != null) {
                for (int i = 0; i < categories.length; i++) {
                    if (categories[i].equals(cat)) {
                        spinnerCategory.setSelection(i);
                        break;
                    }
                }
            }
            
            String type = getIntent().getStringExtra("type");
            if (type != null && type.equals("Income")) {
                rbIncome.setChecked(true);
            } else {
                rbExpense.setChecked(true);
            }

            btnDelete.setVisibility(View.VISIBLE);
        } else {
            etDate.setText(dateFormat.format(calendar.getTime()));
        }

        etDate.setOnClickListener(v -> {
            new android.app.DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                calendar.set(year, month, dayOfMonth);
                etDate.setText(dateFormat.format(calendar.getTime()));
            }, calendar.get(java.util.Calendar.YEAR), calendar.get(java.util.Calendar.MONTH), calendar.get(java.util.Calendar.DAY_OF_MONTH)).show();
        });

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String amountStr = etAmount.getText().toString();
            String date = etDate.getText().toString();
            String category = spinnerCategory.getSelectedItem().toString();
            String type = rbIncome.isChecked() ? "Income" : "Expense";

            if (title.isEmpty() || amountStr.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double amount = Double.parseDouble(amountStr);
            
            if (expenseId != -1) {
                db.updateExpense(expenseId, title, amount, category, date, type);
                Toast.makeText(this, "Entry Updated", Toast.LENGTH_SHORT).show();
            } else {
                db.addExpense(title, amount, category, date, type);
                Toast.makeText(this, "Entry Added", Toast.LENGTH_SHORT).show();
            }
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            if (expenseId != -1) {
                db.deleteExpense(expenseId);
                Toast.makeText(this, "Expense Deleted", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
