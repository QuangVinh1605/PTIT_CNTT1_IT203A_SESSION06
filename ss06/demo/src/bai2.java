class Account {
    // 1. Thuộc tính (Lưu trữ thông tin)
    String username;
    String password;
    String email;

    // 2. Constructor (Khởi tạo đối tượng)
    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // 3. Phương thức đổi mật khẩu
    // Phương thức này nhận vào mật khẩu mới và cập nhật thuộc tính password
    public void changePassword(String newPassword) {
        this.password = newPassword;
        System.out.println("=> Hệ thống: Đã cập nhật mật khẩu mới cho @" + username);
    }

    // 4. Phương thức hiển thị thông tin (Bảo mật: ẩn mật khẩu)
    public void displayProfile() {
        System.out.println("------- THÔNG TIN TÀI KHOẢN -------");
        System.out.println("Tên đăng nhập: " + username);
        System.out.println("Email        : " + email);
        System.out.println("Mật khẩu     : ******** (Đã ẩn)");
        System.out.println("-----------------------------------");
    }
}

public class bai2 {
    public static void main(String[] args) {
        // Khởi tạo đối tượng người dùng mới
        Account user1 = new Account("vinh", "OldPass123", "vinh@gmail.com");

        // Hiển thị thông tin ban đầu
        System.out.println("Trạng thái ban đầu:");
        user1.displayProfile();

        // Thực hiện hành động: Đổi mật khẩu
        user1.changePassword("NewSecret2026");

        // Kiểm tra lại thông tin sau khi thay đổi
        System.out.println("\nTrạng thái sau khi cập nhật:");
        user1.displayProfile();
    }
}