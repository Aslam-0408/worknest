package com.example.workerapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class WorkerAdapter extends RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder> {

    private final Context context;
    private final List<Worker> workerList;

    public WorkerAdapter(Context context, List<Worker> workerList) {
        this.context = context;
        this.workerList = workerList;
    }

    @NonNull
    @Override
    public WorkerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_worker, parent, false);
        return new WorkerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WorkerViewHolder holder, int position) {
        Worker worker = workerList.get(position);

        holder.tvName.setText(worker.getName());
        holder.tvSkills.setText(worker.getSkills());
        
        String details = "Experience: " + worker.getExperience() + "\n" +
                         "Address: " + worker.getAddress() + "\n" +
                         "Age: " + worker.getAge();
        holder.tvDetails.setText(details);

        holder.btnCall.setOnClickListener(v -> {
            String phone = worker.getMobile();
            if (phone != null && !phone.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + phone));
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return workerList.size();
    }

    static class WorkerViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvSkills, tvDetails;
        MaterialButton btnCall;

        public WorkerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.workerName);
            tvSkills = itemView.findViewById(R.id.workerSkills);
            tvDetails = itemView.findViewById(R.id.workerDetails);
            btnCall = itemView.findViewById(R.id.btnCall);
        }
    }
}
