package com.nextgenius.gitaattendance;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerview);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<String> list = new ArrayList<>();
        list.add("semester : 1");
        list.add("semester : 2");
        list.add("semester : 3");
        list.add("semester : 4");
        list.add("semester : 5");
        list.add("semester : 6");
        list.add("semester : 7");
        list.add("semester : 8");
        RecyclerAdapterSemester adapter = new RecyclerAdapterSemester(this,list);
        recyclerView.setAdapter(adapter);

    }
}