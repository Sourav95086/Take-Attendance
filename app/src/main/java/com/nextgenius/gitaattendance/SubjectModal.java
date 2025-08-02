package com.nextgenius.gitaattendance;

import com.google.gson.annotations.SerializedName;

public class SubjectModal {
    @SerializedName("subjects")
    private String subject;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
