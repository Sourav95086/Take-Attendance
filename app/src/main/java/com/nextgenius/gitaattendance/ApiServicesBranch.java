package com.nextgenius.gitaattendance;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface ApiServicesBranch {

    @FormUrlEncoded
    @POST("branch")
    Call<List<BranchModal>> getBranch(
            @Field("semester") int semester
    );
}
