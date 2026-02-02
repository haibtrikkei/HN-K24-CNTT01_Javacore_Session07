package demo_static;

import java.util.Date;

public class Student {
    private int id = 0;
    private String fullName;
    public static String schoolName;
    public static int totalStudents;

    static{  //Gọi là khối lệnh static (sử dụng static)
        schoolName = "Ptit-Rikkei";
        totalStudents = 0;
    }

    public Student() {
    }

    public Student(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public static String getSchoolName() {
        return schoolName;
    }

    public static void setSchoolName(String schoolName) {
        Student.schoolName = schoolName;
    }

    public void show(){
        System.out.println("-------------------");
        System.out.println("Student ID: " + id);
        System.out.println("Student Full Name: " + fullName);
        System.out.println("School Name: " + schoolName);
    }
}
