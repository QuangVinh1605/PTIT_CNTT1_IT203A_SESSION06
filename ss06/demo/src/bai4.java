class Employee {
    private String id;
    private String name;
    private double salary;

    // 1. Constructor không tham số (Default Constructor)
    public Employee() {
        this.id = "Chưa xác định";
        this.name = "Vô danh";
        this.salary = 0.0;
    }

    // 2. Constructor có mã và tên
    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
        this.salary = 0.0; // Lương mặc định là 0
    }

    // 3. Constructor đầy đủ thông tin (Overloading)
    public Employee(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Phương thức hiển thị
    public void displayInfo() {
        System.out.println("ID: " + id + " | Tên: " + name + " | Lương: " + salary + " VND");
    }
}

public class bai4 {
    public static void main(String[] args) {
        // Khởi tạo theo 3 cách khác nhau
        Employee nv1 = new Employee();
        Employee nv2 = new Employee("NV002", "Nguyễn Văn A");
        Employee nv3 = new Employee("NV003", "Trần Thị B", 15000000);

        System.out.println("--- DANH SÁCH NHÂN VIÊN ---");
        nv1.displayInfo();
        nv2.displayInfo();
        nv3.displayInfo();
    }
}