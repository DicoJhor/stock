package com.example.hu_03;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

    private List<Producto> listaProductos;
    private List<Producto> listaOriginal;

    public ProductoAdapter(List<Producto> listaProductos) {
        this.listaProductos = listaProductos;
        this.listaOriginal = new ArrayList<>(listaProductos);
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);
        holder.tvNombre.setText(producto.getNombre());
        holder.tvStock.setText("Stock: " + producto.getStock());
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public void filtrar(String texto) {
        listaProductos.clear();
        if(texto.isEmpty()){
            listaProductos.addAll(listaOriginal);
        } else {
            texto = texto.toLowerCase();
            for(Producto p : listaOriginal){
                if(p.getNombre().toLowerCase().contains(texto)){
                    listaProductos.add(p);
                }
            }
        }
        notifyDataSetChanged();
    }

    public static class ProductoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvStock;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreProducto);
            tvStock = itemView.findViewById(R.id.tvStockProducto);
        }
    }
}
