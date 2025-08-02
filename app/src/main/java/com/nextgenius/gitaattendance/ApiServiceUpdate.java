package com.nextgenius.gitaattendance;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface ApiServiceUpdate {
    @FormUrlEncoded
    @POST("updateAttendence")
    Call<Void> updateAttendance(
            @Field("rollnumber") int rollnumber,
            @Field("subject") String subject,
            @Field("status") Boolean status
    );

}
