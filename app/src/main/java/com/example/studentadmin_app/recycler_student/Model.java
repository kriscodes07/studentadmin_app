package com.example.studentadmin_app.recycler_student;

public class Model {


    String STUDENT_NAME;
    String STUDENT_ROLL_NO;
    String BRANCH;
    String COURSE;


    long STUDENT_MOBILE_NO;


    public Model() {
    }


    public Model(String STUDENT_NAME, String STUDENT_ROLL_NO, String BRANCH, String COURSE, long STUDENT_MOBILE_NO) {
        this.STUDENT_NAME = STUDENT_NAME;
        this.STUDENT_ROLL_NO = STUDENT_ROLL_NO;
        this.BRANCH = BRANCH;
        this.COURSE = COURSE;
        this.STUDENT_MOBILE_NO = STUDENT_MOBILE_NO;
    }

    public String getSTUDENT_NAME() {
        return STUDENT_NAME;
    }

    public void setSTUDENT_NAME(String STUDENT_NAME) {
        this.STUDENT_NAME = STUDENT_NAME;
    }

    public String getSTUDENT_ROLL_NO() {
        return STUDENT_ROLL_NO;
    }

    public void setSTUDENT_ROLL_NO(String STUDENT_ROLL_NO) {
        this.STUDENT_ROLL_NO = STUDENT_ROLL_NO;
    }

    public String getBRANCH() {
        return BRANCH;
    }

    public void setBRANCH(String BRANCH) {
        this.BRANCH = BRANCH;
    }

    public String getCOURSE() {
        return COURSE;
    }

    public void setCOURSE(String COURSE) {
        this.COURSE = COURSE;
    }

    public long getSTUDENT_MOBILE_NO() {
        return STUDENT_MOBILE_NO;
    }

    public void setSTUDENT_MOBILE_NO(long STUDENT_MOBILE_NO) {
        this.STUDENT_MOBILE_NO = STUDENT_MOBILE_NO;
    }
}
