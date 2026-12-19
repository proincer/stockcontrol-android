package com.svalero.stockcontrol.adapter;

import static com.svalero.stockcontrol.util.Constants.PRODUCT_ID;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.domain.Product;
import com.svalero.stockcontrol.view.ProductDetailActivity;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductHolder> {

    private List<Product> products;

    public ProductAdapter(List<Product> products) {
        this.products = products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProductHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.product_item, parent, false);
        return new ProductHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductHolder holder, int position) {
        Product product = products.get(position);
        Context context = holder.itemView.getContext();

        holder.tvDescription.setText(product.getDescription());
        holder.tvCode.setText(context.getString(R.string.material_code_value, product.getMaterialCode()));
        holder.tvStock.setText(context.getString(R.string.stock_value, product.getStock()));

        if (product.getStock() < product.getMinStock()) {
            holder.ivLowStock.setVisibility(View.VISIBLE);
        } else {
            holder.ivLowStock.setVisibility(View.INVISIBLE);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductDetailActivity.class);
            intent.putExtra(PRODUCT_ID, product.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    public class ProductHolder extends RecyclerView.ViewHolder {
        private TextView tvDescription;
        private TextView tvCode;
        private TextView tvStock;
        private ImageView ivLowStock;

        public ProductHolder(@NonNull View itemView) {
            super(itemView);
            tvDescription = itemView.findViewById(R.id.product_item_description);
            tvCode = itemView.findViewById(R.id.product_item_code);
            tvStock = itemView.findViewById(R.id.product_item_stock);
            ivLowStock = itemView.findViewById(R.id.product_item_low_stock);
        }
    }
}
