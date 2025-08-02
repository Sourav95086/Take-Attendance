package com.nextgenius.gitaattendance;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class subjectActivity extends AppCompatActivity {

    TextView textView;
    RecyclerView recyclerView;
    String header;
    int position;
    int semester;
    String branch;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_subject);

        //getting ids

        textView = findViewById(R.id.secheader);
        recyclerView = findViewById(R.id.recyclerview3);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));





        //geting intent

        Intent intent = getIntent();
        header = intent.getStringExtra("branchheader");
        position = intent.getIntExtra("positionbranch",-1);
        semester = intent.getIntExtra("semestersubject",-2);

        //setting header
        textView.setText(header);

        //selecting semester and branch
        Log.d("API","semester is : "+semester+"\n");
        Log.d("API","position is : "+position+"\n");

        if(semester == 0 || semester == 1){
            if(position>=0&&position<=5){
                branch="SEC A";

                //seting retrofit

                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl("http://20.3.2.232:2001/")
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();

                ApiServiceSubject apiServiceSubject = retrofit.create(ApiServiceSubject.class);
                Call<List<SubjectModal>> list = apiServiceSubject.getSubjects(semester+1,branch);
                list.enqueue(new Callback<List<SubjectModal>>() {
                    @Override
                    public void onResponse(Call<List<SubjectModal>> call, Response<List<SubjectModal>> response) {
                        if(response.isSuccessful() && response.body() != null){
                            List<SubjectModal> subjects = response.body();
                            ArrayList<SubjectModal> list = new ArrayList<>();
                            list = (ArrayList)subjects;
                            for(SubjectModal subject : subjects){
                                Log.d("API","sub : "+subject.getSubject()+"\n");
                            }
                            ArrayList<String> subject = new ArrayList<>();
                            for(int i =0 ; i<list.size() ; i++){
                                subject.add(list.get(i).getSubject());
                            }
                            RecyclerAdapterSubjects adapter = new RecyclerAdapterSubjects(subjectActivity.this,subject);
                            recyclerView.setAdapter(adapter);
                        }else{
                            Log.d("API", "response error");
                        }
                    }

                    @Override
                    public void onFailure(Call<List<SubjectModal>> call, Throwable throwable) {
                        Log.d("API", "Error : "+throwable.getMessage());
                    }
                });
            }else{
                branch = "SEC G";
                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl("http://20.3.2.232:2001/")
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();

                ApiServiceSubject apiServiceSubject = retrofit.create(ApiServiceSubject.class);
                Call<List<SubjectModal>> list = apiServiceSubject.getSubjects(semester+1,branch);
                list.enqueue(new Callback<List<SubjectModal>>() {
                    @Override
                    public void onResponse(Call<List<SubjectModal>> call, Response<List<SubjectModal>> response) {
                        if(response.isSuccessful() && response.body() != null){
                            List<SubjectModal> subjects = response.body();
                            ArrayList<SubjectModal> list = new ArrayList<>();
                            list = (ArrayList)subjects;
                            for(SubjectModal subject : subjects){
                                Log.d("API","sub : "+subject.getSubject()+"\n");
                            }
                            ArrayList<String> subject = new ArrayList<>();
                            for(int i =0 ; i<list.size() ; i++){
                                subject.add(list.get(i).getSubject());
                            }
                            RecyclerAdapterSubjects adapter = new RecyclerAdapterSubjects(subjectActivity.this,subject);
                            recyclerView.setAdapter(adapter);
                        }else{
                            Log.d("API", "response error");
                        }
                    }

                    @Override
                    public void onFailure(Call<List<SubjectModal>> call, Throwable throwable) {
                        Log.d("API", "Error : "+throwable.getMessage());
                    }
                });
            }
        }else{
            Toast.makeText(this, "right know dont have data", Toast.LENGTH_SHORT).show();
        }






    }
}