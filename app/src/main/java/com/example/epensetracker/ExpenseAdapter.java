package com.example.epensetracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ViewHolder> {

    private List<Expense> list;
    private OnItemClickListener listener;
    private OnItemLongClickListener longListener;

    public interface OnItemClickListener {
        void onItemClick(Expense expense);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Expense expense, View view);
    }

    public ExpenseAdapter(List<Expense> list, OnItemClickListener listener, OnItemLongClickListener longListener) {
        this.list = list;
        this.listener = listener;
        this.longListener = longListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Expense expense = list.get(position);
        holder.tvTitle.setText(expense.getTitle());
        holder.tvAmount.setText("₹" + String.format("%.2f", expense.getAmount()));
        
        if ("Income".equals(expense.getType())) {
            holder.tvAmount.setTextColor(android.graphics.Color.parseColor("#4CAF50"));
        } else {
            holder.tvAmount.setTextColor(android.graphics.Color.parseColor("#F44336"));
        }
        
        holder.tvDate.setText(expense.getDate());
        
        String cat = expense.getCategory();
        String icon = "📝";
        if (cat != null) {
            switch (cat) {
                case "Food": icon = "🍔"; break;
                case "Transport": icon = "🚗"; break;
                case "Bills": icon = "💡"; break;
                case "Entertainment": icon = "🎬"; break;
                case "Shopping": icon = "🛍️"; break;
                case "Health": icon = "💊"; break;
            }
        }
        holder.tvCategoryIcon.setText(icon);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(expense));
        holder.itemView.setOnLongClickListener(v -> {
            if (longListener != null) {
                longListener.onItemLongClick(expense, v);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvAmount, tvDate, tvCategoryIcon;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvCategoryIcon = itemView.findViewById(R.id.tvCategoryIcon);
        }
    }
}
