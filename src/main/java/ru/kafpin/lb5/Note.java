package ru.kafpin.lb5;

public class Note {
    private String nameObj;
    private String teacherId;
    private String studentId;
    private int score;

    public Note() {
        this("", "", "", 0);
    }

    public Note(String nameObj, String teacherId, String studentId, int score) {
        this.nameObj = nameObj;
        this.teacherId = teacherId;
        this.studentId = studentId;
        this.score = score;
    }

    public String getNameObj() {
        return nameObj;
    }

    public void setNameObj(String nameObj) {
        this.nameObj = nameObj;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}