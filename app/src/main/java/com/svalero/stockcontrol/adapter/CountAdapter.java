package com.svalero.stockcontrol.adapter;

import static com.svalero.stockcontrol.util.Constants.COUNT_ID;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.domain.InventoryCount;
import com.svalero.stockcontrol.view.CountFormActivity;

import java.util.List;

public class CountAdapter extends RecyclerView.Adapter<CountAdapter.CountHolder> {

    private List<InventoryCount> counts;

    public CountAdapter(List<InventoryCount> counts) {
        this.counts = counts;
    }

    public void setCounts(List<InventoryCount> counts) {
        this.counts = counts;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CountHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.count_item, parent, false);
        return new CountHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CountHolder holder, int position) {
        InventoryCount count = counts.get(position);
        Context context = holder.itemView.getContext();

        holder.tvDescription.setText(count.getProductDescription());
        holder.tvQuantity.setText(context.getString(R.string.counted_value,
                count.getCountedQuantity(), count.getMaterialCode()));
        holder.tvDate.setText(count.getCountDate());
        holder.cbReviewed.setChecked(count.isReviewed());

        // Tapping a count opens the form in edit mode
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, CountFormActivity.class);
            intent.putExtra(COUNT_ID, count.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return counts.size();
    }

    public class CountHolder extends RecyclerView.ViewHolder {
        private TextView tvDescription;
        private TextView tvQuantity;
        private TextView tvDate;
        private CheckBox cbReviewed;

        public CountHolder(@NonNull View itemView) {
            super(itemView);
            tvDescription = itemView.findViewById(R.id.count_item_description);
            tvQuantity = itemView.findViewById(R.id.count_item_quantity);
            tvDate = itemView.findViewById(R.id.count_item_date);
            cbReviewed = itemView.findViewById(R.id.count_item_reviewed);
        }
    }
}
