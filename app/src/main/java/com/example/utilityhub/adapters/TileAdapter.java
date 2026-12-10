package com.example.utilityhub.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.utilityhub.R;
import com.example.utilityhub.databinding.ItemTileBinding;
import com.example.utilityhub.models.TileItem;
import java.util.List;

public final class TileAdapter extends RecyclerView.Adapter<TileAdapter.TileViewHolder> {
    private final Context context;
    private final List<TileItem> tileList;

    public TileAdapter(Context context, List<TileItem> tileList) {
        this.context = context;
        this.tileList = tileList;
    }

    @NonNull @Override
    public TileViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTileBinding binding = ItemTileBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new TileViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TileViewHolder holder, int position) {
        TileItem item = tileList.get(position);
        holder.binding.textTileTitle.setText(item.getTitle());
        holder.binding.imageTileIcon.setImageResource(item.getIconResId());
        holder.binding.tileRoot.setOnClickListener(view -> {
            if (item.getTargetActivity() != null) {
                context.startActivity(new Intent(context, item.getTargetActivity()));
            } else {
                Toast.makeText(context,
                        item.getTitle() + " " + context.getString(R.string.under_development),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override public int getItemCount() { return tileList.size(); }

    static final class TileViewHolder extends RecyclerView.ViewHolder {
        final ItemTileBinding binding;
        TileViewHolder(ItemTileBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
