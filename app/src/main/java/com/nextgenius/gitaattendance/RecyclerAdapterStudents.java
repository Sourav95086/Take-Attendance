package com.nextgenius.gitaattendance;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerAdapterStudents extends RecyclerView.Adapter<RecyclerAdapterStudents.ViewHolder> {

    Context context;
    ArrayList<studentModal> list;

    RecyclerAdapterStudents(Context context , ArrayList<studentModal> list ){
        this.context = context;
        this.list = list;

    }
    @NonNull
    @Override
    public RecyclerAdapterStudents.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.studentrows,parent,false);
        ViewHolder view = new ViewHolder(v);
        return view;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        studentModal att = list.get(position);
        holder.text1.setText(list.get(position).name);
        holder.text2.setText(String.valueOf(list.get(position).rollnumber));

        //holder.aSwitch.setOnCheckedChangeListener(null);

        holder.aSwitch.setChecked(att.isPresent());

        holder.aSwitch.setOnCheckedChangeListener((buttonView, isChecked) ->{
            att.setPresent(isChecked);
                });

    }



    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text1 , text2 ;
        LinearLayout linearLayout;
        Switch aSwitch;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(R.id.name);
            text2 = itemView.findViewById(R.id.rollnumber);
            linearLayout = itemView.findViewById(R.id.body1);
            aSwitch = itemView.findViewById(R.id.mark);
        }
    }

    public ArrayList<studentModal> getAttendanceList() {
        return list;
    }
}
