package demo_static;

public class GiaTriBienStatic {
    public static void main(String[] args) {
        Student s1,s2,s3;

        s1 = new Student(1,"Nguyễn Hùng Cường");
        Student.totalStudents++;
        s2 = new Student(2, "Phạm Thị Hà");
        Student.totalStudents++;
        s3 = new Student(3, "Nguyễn Mạnh Đức");
        Student.totalStudents++;

        s1.show();
        s2.show();
        s3.show();
        System.out.println(" Tổng số sinh viên hiện tại: "+Student.totalStudents);

        // gan lai gia tri cho School Nam
        Student.schoolName = "Học viện bưu chính viễn thông I";
        s1.show();
        s2.show();
        s3.show();
        System.out.println(" Tổng số sinh viên hiện tại: "+Student.totalStudents);
    }
}
