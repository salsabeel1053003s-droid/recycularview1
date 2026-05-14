package com.example.semester2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.AppViewHolder> {

    private List<AppItem> appList;

    public AppAdapter(List<AppItem> appList) {
        this.appList = appList;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_app_row, parent, false);
        return new AppViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        AppItem app = appList.get(position);
        holder.tvRank.setText(String.valueOf(app.getRank()));
        holder.tvAppName.setText(app.getName());
        holder.tvCategory.setText(app.getCategory());
        holder.tvStats.setText(app.getRating() + " ★  " + app.getSize());
        holder.ivAppIcon.setImageResource(app.getIconRes());
    }

    @Override
    public int getItemCount() {
        return appList.size();
    }

    public static class AppViewHolder extends RecyclerView.ViewHolder {
        TextView tvRank, tvAppName, tvCategory, tvStats;
        ImageView ivAppIcon;

        public AppViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRank = itemView.findViewById(R.id.tvRank);
            tvAppName = itemView.findViewById(R.id.tvAppName);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvStats = itemView.findViewById(R.id.tvStats);
            ivAppIcon = itemView.findViewById(R.id.ivAppIcon);
        }
    }
}