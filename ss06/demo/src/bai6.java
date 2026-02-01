class User {
    // 1. Thuộc tính private (Encapsulation)
    private int id;
    private String username;
    private String password;
    private String email;

    // 2. Constructor khởi tạo đầy đủ
    public User(int id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        setPassword(password); // Dùng setter để kiểm tra logic ngay khi khởi tạo
        setEmail(email);       // Dùng setter để kiểm tra logic ngay khi khởi tạo
    }

    // 3. Getter và Setter với các điều kiện kiểm soát (Validation)
    public int getId() { return id; }

    public String getUsername() { return username; }

    public String getPassword() { return password; }

    // Setter cho Password: Không cho phép rỗng
    public void setPassword(String password) {
        if (password != null && !password.trim().isEmpty()) {
            this.password = password;
        } else {
            System.out.println("=> Lỗi: Password không được để trống!");
            this.password = "Default@123"; // Gán mật khẩu mặc định nếu sai
        }
    }

    public String getEmail() { return email; }

    // Setter cho Email: Kiểm tra xem có chứa ký tự '@' hay không
    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("=> Lỗi: Email '" + email + "' không hợp lệ!");
            this.email = "unknown@example.com";
        }
    }

    // 4. Phương thức hiển thị (Ẩn password để bảo mật)
    public void displayUser() {
        System.out.println("ID: " + id + " | User: " + username + " | Email: " + email + " | Pass: ********");
    }
}

public class bai6 {
    public static void main(String[] args) {
        // Trường hợp 1: Dữ liệu đúng
        System.out.println("--- Khởi tạo User 1 (Đúng) ---");
        User u1 = new User(1, "nguyenvana", "pass123", "vana@gmail.com");
        u1.displayUser();

        // Trường hợp 2: Dữ liệu sai (Password rỗng và Email thiếu '@')
        System.out.println("\n--- Khởi tạo User 2 (Sai dữ liệu) ---");
        User u2 = new User(2, "tran_b", "   ", "tranb_gmail.com");
        u2.displayUser();

        // Thử cập nhật lại Email đúng cho User 2
        System.out.println("\n--- Cập nhật lại Email cho User 2 ---");
        u2.setEmail("tranb@gmail.com");
        u2.displayUser();
    }
}