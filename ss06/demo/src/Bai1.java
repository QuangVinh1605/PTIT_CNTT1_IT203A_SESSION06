// Định nghĩa khuôn mẫu Sinh viên
class Student {
    // 1. Các thuộc tính (Fields)
    String studentID;
    String fullName;
    int birthYear;
    double averageScore;

    // 2. Constructor (Hàm khởi tạo) có tham số
    // Mục đích: Để khi "đúc" ra một sinh viên, ta truyền ngay thông tin vào
    public Student(String id, String name, int year, double score) {
        this.studentID = id;
        this.fullName = name;
        this.birthYear = year;
        this.averageScore = score;
    }

    // 3. Phương thức (Method) hiển thị thông tin
    public void displayInfo() {
        System.out.println("--------------------------------");
        System.out.println("Mã SV: " + studentID);
        System.out.println("Họ tên: " + fullName);
        System.out.println("Năm sinh: " + birthYear);
        System.out.println("Điểm TB: " + averageScore);
    }
}

// Lớp chứa hàm chạy chương trình
public class Bai1 {
    public static void main(String[] args) {
        // 4. Khởi tạo các đối tượng (Objects) từ khuôn mẫu Student
        Student sv1 = new Student("SV001", "Nguyễn Văn A", 2005, 8.5);
        Student sv2 = new Student("SV002", "Trần Thị B", 2006, 9.2);

        // 5. Gọi phương thức để xem kết quả
        System.out.println("=== THÔNG TIN SINH VIÊN ===");
        sv1.displayInfo();
        sv2.displayInfo();
    }
}