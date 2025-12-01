package com.example.epensetracker;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.ArrayList;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private ExpenseAdapter adapter;
    private DatabaseHelper db;
    private TextView tvBalance, tvIncome, tvExpense, tvMonth;
    private Calendar currentMonth;
    private SimpleDateFormat monthFormat = new SimpleDateFormat("MMMM yyyy", Locale.getDefault());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recyclerView);
        tvBalance = view.findViewById(R.id.tvBalance);
        tvIncome = view.findViewById(R.id.tvIncome);
        tvExpense = view.findViewById(R.id.tvExpense);
        tvMonth = view.findViewById(R.id.tvMonth);
        FloatingActionButton fab = view.findViewById(R.id.fabAdd);
        ImageView btnPrev = view.findViewById(R.id.btnPrevMonth);
        ImageView btnNext = view.findViewById(R.id.btnNextMonth);
        
        db = new DatabaseHelper(requireContext());
        currentMonth = Calendar.getInstance();

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        fab.setOnClickListener(v -> startActivity(new Intent(getContext(), AddExpenseActivity.class)));
        
        btnPrev.setOnClickListener(v -> {
            currentMonth.add(Calendar.MONTH, -1);
            loadExpenses();
        });

        btnNext.setOnClickListener(v -> {
            currentMonth.add(Calendar.MONTH, 1);
            loadExpenses();
        });


        registerForContextMenu(tvBalance);

        loadExpenses();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadExpenses();
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.tvBalance) {
            requireActivity().getMenuInflater().inflate(R.menu.context_menu, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_copy) {
            ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Total Balance", tvBalance.getText());
            if (clipboard != null) {
                clipboard.setPrimaryClip(clip);
                Toast.makeText(getContext(), "Copied to clipboard", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void loadExpenses() {
        if (getContext() == null) return;
        
        tvMonth.setText(monthFormat.format(currentMonth.getTime()));
        
        List<Expense> allExpenses = db.getAllExpenses();
        List<Expense> filteredList = new ArrayList<>();
        
        double totalIncome = 0;
        double totalExpense = 0;
        
        int targetMonth = currentMonth.get(Calendar.MONTH);
        int targetYear = currentMonth.get(Calendar.YEAR);
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        Calendar expenseDate = Calendar.getInstance();

        for (Expense e : allExpenses) {
            String date = e.getDate();
            if (date != null && !date.isEmpty()) {
                try {
                    expenseDate.setTime(sdf.parse(date));
                    int m = expenseDate.get(Calendar.MONTH);
                    int y = expenseDate.get(Calendar.YEAR);
                    
                    if (m == targetMonth && y == targetYear) {
                        filteredList.add(e);
                        if ("Income".equals(e.getType())) {
                            totalIncome += e.getAmount();
                        } else {
                            totalExpense += e.getAmount();
                        }
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
        
        double balance = totalIncome - totalExpense;
        
        tvBalance.setText("₹" + String.format("%.2f", balance));
        tvIncome.setText("₹" + String.format("%.2f", totalIncome));
        tvExpense.setText("₹" + String.format("%.2f", totalExpense));

        adapter = new ExpenseAdapter(filteredList, 
            expense -> {
                Intent intent = new Intent(getContext(), AddExpenseActivity.class);
                intent.putExtra("id", expense.getId());
                intent.putExtra("title", expense.getTitle());
                intent.putExtra("amount", expense.getAmount());
                intent.putExtra("category", expense.getCategory());
                intent.putExtra("date", expense.getDate());
                intent.putExtra("type", expense.getType());
                startActivity(intent);
            },
            (expense, view) -> showPopupMenu(view, expense)
        );
        recyclerView.setAdapter(adapter);
    }

    private void showPopupMenu(View view, Expense expense) {
        PopupMenu popup = new PopupMenu(getContext(), view);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.action_delete) {
                db.deleteExpense(expense.getId());
                loadExpenses();
                Toast.makeText(getContext(), "Deleted", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_share) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Expense: " + expense.getTitle() + " - " + expense.getAmount());
                startActivity(Intent.createChooser(shareIntent, "Share via"));
                return true;
            }
            return false;
        });
        popup.show();
    }
}
