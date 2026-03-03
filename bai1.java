class ClassRoom {
    private String studentName;
    public static double classFund = 0.0;

    public ClassRoom(String studentName) {
        this.studentName = studentName;
    }

    public void contributeFund(double amount) {
        if (amount > 0) {
            classFund += amount;
            System.out.println(studentName + " đã đóng " + amount + " VND vào quỹ lớp.");
        }
    }

    public static void displayClassFund() {
        System.out.println("Tổng quỹ lớp hiện tại: " + classFund + " VND");
        System.out.println("----------------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- TRẠNG THÁI QUỸ LỚP BAN ĐẦU ---");
        ClassRoom.displayClassFund();

        ClassRoom student1 = new ClassRoom("Dương Gia Huy");
        ClassRoom student2 = new ClassRoom("Nguyễn Phương Trang");
        ClassRoom student3 = new ClassRoom("Lê Văn C");

        System.out.println("--- CÁC GIAO DỊCH ĐÓNG QUỸ ---");
        student1.contributeFund(50000);
        student2.contributeFund(100000);

        System.out.println("\n--- TRẠNG THÁI QUỸ LỚP LẦN 1 ---");
        ClassRoom.displayClassFund();

        System.out.println("--- CÁC GIAO DỊCH ĐÓNG QUỸ TIẾP THEO ---");
        student3.contributeFund(150000);

        System.out.println("\n--- TRẠNG THÁI QUỸ LỚP LẦN 2 ---");
        ClassRoom.displayClassFund();
    }
}