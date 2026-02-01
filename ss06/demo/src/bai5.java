class Book {
    // 1. Thuộc tính (Instance Variables)
    private String title;
    private String author;
    private double price;

    // 2. Constructor có tham số trùng tên với thuộc tính
    public Book(String title, String author, double price) {
        // title (bên trái) là thuộc tính của đối tượng
        // title (bên phải) là tham số truyền vào từ hàm main
        this.title = title;
        this.author = author;
        this.price = price;

        // Giải thích: this đại diện cho "đối tượng hiện tại" đang được tạo ra
    }

    // 3. Phương thức hiển thị
    public void displayInfo() {
        System.out.println("Sách: " + this.title);
        System.out.println("Tác giả: " + this.author);
        System.out.println("Giá: " + this.price + " VND");
        System.out.println("-------------------------");
    }
}

public class bai5 {
    public static void main(String[] args) {
        // Khởi tạo đối tượng
        Book b1 = new Book("Dế Mèn Phiêu Lưu Ký", "Tô Hoài", 55000);
        Book b2 = new Book("Lập trình Java", "Gemini", 120000);

        System.out.println("=== THÔNG TIN SÁCH ===");
        b1.displayInfo();
        b2.displayInfo();
    }
}