class Student {
    private String studentId;
    private String studentName;

    public static int totalStudent = 0;

    public Student(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        totalStudent++;
    }

    public void displayInfo() {
        System.out.println("Mã SV: " + studentId + " | Tên SV: " + studentName);
    }

    public static void displayTotalStudents() {
        System.out.println("Tổng số sinh viên hiện có: " + totalStudent);
        System.out.println("-----------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- KHI CHƯA TẠO SINH VIÊN ---");
        Student.displayTotalStudents();

        Student sv1 = new Student("SV001", "Dương Gia Huy");
        Student sv2 = new Student("SV002", "Nguyễn Phương Trang");
        Student sv3 = new Student("SV003", "Trần Văn C");

        System.out.println("--- DANH SÁCH SINH VIÊN ---");
        sv1.displayInfo();
        sv2.displayInfo();
        sv3.displayInfo();
        System.out.println("-----------------------------------");

        System.out.println("--- KHI ĐÃ TẠO SINH VIÊN ---");
        Student.displayTotalStudents();
    }
}