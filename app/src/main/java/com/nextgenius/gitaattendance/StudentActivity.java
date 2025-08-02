package com.nextgenius.gitaattendance;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;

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
import retrofit2.http.Header;

public class StudentActivity extends AppCompatActivity {

    TextView textView;
    RecyclerView recyclerView;
    String branch="SEC E";
    Button submit;
    RecyclerAdapterStudents adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student);




        Intent intent = getIntent();
        String header = intent.getStringExtra("SubjectName");


        textView=findViewById(R.id.subject);
        recyclerView = findViewById(R.id.recyclerview4);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        submit= findViewById(R.id.submit);

        textView.setText(header);

//        ArrayList<studentModal> modal = new ArrayList<>();
//        modal.add(new studentModal("sourav",2402139));
//        RecyclerAdapterStudents adapter = new RecyclerAdapterStudents(this,modal);
//        recyclerView.setAdapter(adapter);

        //retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://20.3.2.232:1000/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiServicesStudent apiServicesStudent = retrofit.create(ApiServicesStudent.class);
        Call<List<studentModal>> list = apiServicesStudent.getStudent(branch);
        list.enqueue(new Callback<List<studentModal>>() {
            @Override
            public void onResponse(Call<List<studentModal>> call, Response<List<studentModal>> response) {
                if(response.isSuccessful() && response.body() != null){
                    List<studentModal> students = response.body();
                    for(studentModal student : students){
                        Log.d("API",""+student.getName()+"\n");
                    }
                    ArrayList<studentModal> studentsdata = (ArrayList)students;
                     adapter = new RecyclerAdapterStudents(StudentActivity.this,studentsdata);
                    recyclerView.setAdapter(adapter);
                }else{
                    Log.e("API", "Fetch error - Response code: " + response.code() + ", Message: " + response.message());

                }
            }

            @Override
            public void onFailure(Call<List<studentModal>> call, Throwable throwable) {
                Log.d("API","Error ; "+throwable.getMessage());
            }
        });


        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<studentModal> stu = adapter.getAttendanceList();
                for(studentModal s : stu){
                    Log.d("STUDENT","student name : "+s.getName()+" attendence : "+(s.isPresent() ? "present":"Absent"));
                }
            }
        });



    }
}