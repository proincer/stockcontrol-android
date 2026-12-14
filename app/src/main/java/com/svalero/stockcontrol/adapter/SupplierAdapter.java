package com.svalero.stockcontrol.adapter;

import static com.svalero.stockcontrol.util.Constants.SUPPLIER_ID;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.domain.Supplier;
import com.svalero.stockcontrol.view.SupplierFormActivity;

import java.util.List;

public class SupplierAdapter extends RecyclerView.Adapter<SupplierAdapter.SupplierHolder> {

    private List<Supplier> suppliers;

    public SupplierAdapter(List<Supplier> suppliers) {
        this.suppliers = suppliers;
    }

    public void setSuppliers(List<Supplier> suppliers) {
        this.suppliers = suppliers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SupplierHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.supplier_item, parent, false);
        return new SupplierHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SupplierHolder holder, int position) {
        Supplier supplier = suppliers.get(position);
        Context context = holder.itemView.getContext();

        holder.tvName.setText(supplier.getName());
        holder.tvCode.setText(supplier.getSupplierCode());
        holder.tvInfo.setText(context.getString(R.string.supplier_info_value,
                supplier.getRating(), supplier.getDeliveryDays()));

        // Tapping a supplier opens the form in edit mode
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, SupplierFormActivity.class);
            intent.putExtra(SUPPLIER_ID, supplier.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return suppliers.size();
    }

    public class SupplierHolder extends RecyclerView.ViewHolder {
        private TextView tvName;
        private TextView tvCode;
        private TextView tvInfo;

        public SupplierHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.supplier_item_name);
            tvCode = itemView.findViewById(R.id.supplier_item_code);
            tvInfo = itemView.findViewById(R.id.supplier_item_info);
        }
    }
}
