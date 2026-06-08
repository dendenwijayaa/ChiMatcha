package com.example.chimatcha;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import android.content.Intent;

public class BranchAdapter extends RecyclerView.Adapter<BranchAdapter.ViewHolder> {

    private Context context;
    private List<BranchItem> branches;

    public BranchAdapter(Context context, List<BranchItem> branches) {
        this.context = context;
        this.branches = branches;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_branch, parent, false);
        return new ViewHolder(view);
    }

    @Override

    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BranchItem branch = branches.get(position);
        holder.tvName.setText(branch.getName());
        holder.tvAddress.setText("1." + (position + 2) + " km");
        holder.tvRating.setText("4." + (7 - position));

        if (branch.getImageResId() != 0) {
            holder.ivBranch.setImageResource(branch.getImageResId());
        } else {
            holder.ivBranch.setBackgroundResource(R.drawable.bg_image_placeholder);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, BranchDetailActivity.class);
            intent.putExtra("branch_name", branch.getName());
            intent.putExtra("branch_address", branch.getAddress());
            intent.putExtra("branch_image", branch.getImageResId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return branches != null ? branches.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivBranch;
        TextView tvName, tvAddress, tvRating;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivBranch = itemView.findViewById(R.id.iv_branch);
            tvName = itemView.findViewById(R.id.tv_branch_name);
            tvAddress = itemView.findViewById(R.id.tv_branch_address);
            tvRating = itemView.findViewById(R.id.tv_opening_hours);
        }
    }
}