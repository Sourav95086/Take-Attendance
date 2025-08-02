package com.nextgenius.gitaattendance;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerAdapterSemester extends RecyclerView.Adapter<RecyclerAdapterSemester.ViewHolder> {

    Context context;
    ArrayList<String> list;
    RecyclerAdapterSemester(Context context , ArrayList<String> list){
        this.context = context;
        this.list = list;
    }
    @NonNull
    @Override
    public RecyclerAdapterSemester.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.rows,parent,false);
        ViewHolder view = new ViewHolder(v);
        return view;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerAdapterSemester.ViewHolder holder, int position) {
        holder.text.setText(list.get(position));
        holder.linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, branch_activity.class);
                intent.putExtra("header",list.get(position));
                intent.putExtra("position",position);
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text;
        LinearLayout linearLayout;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.text);
            linearLayout = itemView.findViewById(R.id.body);
        }
    }
}
