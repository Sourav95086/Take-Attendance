package com.nextgenius.gitaattendance;



import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerAdapterSubjects extends RecyclerView.Adapter<RecyclerAdapterSubjects.ViewHolder> {

    Context context;
    ArrayList<String> list;
    RecyclerAdapterSubjects(Context context , ArrayList<String> list){
        this.context = context;
        this.list = list;
    }
    @NonNull
    @Override
    public RecyclerAdapterSubjects.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.rows,parent,false);
        ViewHolder view = new ViewHolder(v);
        return view;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.text.setText(list.get(position));
        holder.linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("API","adapter started");
            Intent intent = new Intent(context, StudentActivity.class);
                Log.d("API","intent created");
            intent.putExtra("SubjectName",list.get(position));
                Log.d("API",""+list.get(position));

                Log.d("API","extra created");
            context.startActivity(intent);
            Log.d("API","activity started new");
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

