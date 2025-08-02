package com.nextgenius.gitaattendance;

import com.google.gson.annotations.SerializedName;

public class studentModal {
    @SerializedName("student_name")
    String name;
    @SerializedName("roll_number")
    int rollnumber;
    boolean isPresent;

    public boolean isPresent() {
        return isPresent;
    }

    public void setPresent(boolean present) {
        isPresent = present;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollnumber() {
        return rollnumber;
    }

    public void setRollnumber(int rollnumber) {
        this.rollnumber = rollnumber;
    }



}
