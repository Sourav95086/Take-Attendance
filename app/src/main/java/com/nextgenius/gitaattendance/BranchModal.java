package com.nextgenius.gitaattendance;

import com.google.gson.annotations.SerializedName;

public class BranchModal {
    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @SerializedName("branch")
    private String branch ;
    @SerializedName("id")
    private int id ;
}
