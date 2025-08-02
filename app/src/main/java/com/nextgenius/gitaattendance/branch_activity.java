package com.nextgenius.gitaattendance;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class branch_activity extends AppCompatActivity {

    TextView header;
    RecyclerView recyclerView;

    String headerstring;
    int semester;
    ArrayList<BranchModal> branchlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_branch);

        //setting ids


        header = findViewById(R.id.header);
        recyclerView = findViewById(R.id.recyclerview2);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        //detrmining semester
        Intent intent = getIntent();
        semester = intent.getIntExtra("position",-1);
        int check = -1;
        if(semester == 0 || semester == 1){
            check = 1;
        }else{
            check = 0;
        }







        //creating retrofit

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://20.3.2.232:2000/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiServicesBranch apiServicesBranch = retrofit.create(ApiServicesBranch.class);

        Call<List<BranchModal>> list = apiServicesBranch.getBranch(check);
        list.enqueue(new Callback<List<BranchModal>>() {
            @Override
            public void onResponse(Call<List<BranchModal>> call, Response<List<BranchModal>> response) {
                if(response.isSuccessful()&&response.body() != null){
                    List<BranchModal> branch = response.body();
                    for(BranchModal branches : branch){
                        Log.d("API","branches are "+branches.getBranch()+"\n");
                    }
                        branchlist = (ArrayList)branch;
                    ArrayList<String> array1 = new ArrayList<>();
                    for(int i =0 ; i<branchlist.size() ; i++){
                        array1.add(branchlist.get(i).getBranch())  ;
                    }


                    //setting recycler adapter
                    RecyclerAdapterBranch adapter = new RecyclerAdapterBranch(branch_activity.this,array1,semester);
                    recyclerView.setAdapter(adapter);
                }else{
                    Log.e("API","fetching fail");
                }
            }

            @Override
            public void onFailure(Call<List<BranchModal>> call, Throwable throwable) {
               Log.e("API","ERROR : "+throwable.getMessage());
            }
        });


        //setting header
        headerstring = intent.getStringExtra("header");
        header.setText(headerstring);




    }
}