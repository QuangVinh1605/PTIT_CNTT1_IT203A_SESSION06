class Product {
    // 1. Thuộc tính private: Không cho phép truy cập trực tiếp từ bên ngoài lớp
    private String id;
    private String name;
    private double price;

    // 2. Constructor
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        // Sử dụng luôn setter trong constructor để đảm bảo quy tắc kiểm tra giá
        setPrice(price);
    }

    // 3. Getter và Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    // Setter cho giá: Nơi thực hiện kiểm soát dữ liệu (Validation)
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("=> Lỗi: Giá bán phải lớn hơn 0! (Giá giữ nguyên hoặc mặc định)");
        }
    }

    // 4. Phương thức hiển thị
    public void displayInfo() {
        System.out.println("Sản phẩm: " + name + " [" + id + "] - Giá: " + price + " VND");
    }
}

public class bai3 {
    public static void main(String[] args) {
        // Khởi tạo sản phẩm hợp lệ
        Product p1 = new Product("P001", "Laptop Gaming", 25000000);
        p1.displayInfo();

        // Thử thay đổi giá không hợp lệ (Số âm)
        System.out.println("\n--- Thử cập nhật giá -500.000 ---");
        p1.setPrice(-500000);
        p1.displayInfo(); // Giá vẫn sẽ là 25tr, không bị đổi thành số âm

        // Thử cập nhật giá hợp lệ
        System.out.println("\n--- Thử cập nhật giá 27.000.000 ---");
        p1.setPrice(27000000);
        p1.displayInfo();
    }
}