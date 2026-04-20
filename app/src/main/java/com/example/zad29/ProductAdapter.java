package com.example.zad29;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> list;

    public ProductAdapter(List<Product> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, quantity;

        public ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.nameText);
            quantity = v.findViewById(R.id.quantityText);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int i) {
        Product p = list.get(i);
        h.name.setText(p.name);
        h.quantity.setText("Ilość: " + p.quantity);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}