package com.nextgenius.gitaattendance;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface ApiServiceSubject {

    @FormUrlEncoded
    @POST("subject")
    Call<List<SubjectModal>> getSubjects(
            @Field("semester") int semester ,
            @Field("branch") String branch
    );

}
