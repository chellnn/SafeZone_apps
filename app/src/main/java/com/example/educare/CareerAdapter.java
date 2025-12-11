package com.example.educare;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CareerAdapter extends RecyclerView.Adapter<CareerAdapter.ViewHolder> {

    private final Context context;
    private final List<CareerModel> careerList;

    public CareerAdapter(Context context, List<CareerModel> careerList) {
        this.context = context;
        this.careerList = careerList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_career, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CareerModel model = careerList.get(position);

        holder.tvTitle.setText(model.getTitle());
        holder.tvCompany.setText(model.getCompany());
        holder.tvDetail.setText(model.getDetail());
        holder.tvDescription.setText(model.getDescription());
        holder.imgPoster.setImageResource(model.getPoster());

//        holder.itemView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // In a real app, you would navigate to a CareerDetailActivity.
//                // For this project, we'll show a simple Toast with the description.
//                Toast.makeText(context, "Detail: " + model.getDescription(), Toast.LENGTH_LONG).show();
//            }
//        });
    }

    @Override
    public int getItemCount() {
        return careerList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView tvTitle;
        public TextView tvCompany;
        public TextView tvDetail;
        public TextView tvDescription;
        public ImageView imgPoster;

        public ViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvCompany = itemView.findViewById(R.id.tv_company);
            tvDetail = itemView.findViewById(R.id.tv_detail);
            tvDescription = itemView.findViewById(R.id.tv_description);
            imgPoster = itemView.findViewById(R.id.img_poster);

        }
    }
}