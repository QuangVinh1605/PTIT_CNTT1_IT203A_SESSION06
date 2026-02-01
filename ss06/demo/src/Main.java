//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Book book1=new Book();
        book1.setMaSach("b001");
        book1.setTenSach("lap trinh java");
        book1.setTacGia("bui thanh hai");
        book1.setNhaXuatBan("rikkeiedu");
        book1.setNamXuatBan(2023);
        book1.setSoTrang(36);
        book1.setGiaTien(36000);

        Book book2=new Book("b002",
                "Cau truc du lieu va giai thuat","nguyen cong huong","rikkeiacademy",2036,18,18000);
        System.out.println("thong tin sach :");
        System.out.println("ma sach: " +book1.getMaSach());
        System.out.println("ten sach: "+book1.getTenSach());
        System.out.println("ten tac gia: "+book1.getTacGia());
        System.out.println("ten nha xuat ban: "+book1.getNhaXuatBan());
        System.out.println("nam xuat ban: "+book1.getNamXuatBan());
        System.out.println("so trang: "+book1.getSoTrang());
        System.out.println("gia tien: "+book1.getGiaTien());
        System.out.println("-----------------------------");
        System.out.println("ma sach: " +book2.getMaSach());
        System.out.println("ten sach: "+book2.getTenSach());
        System.out.println("ten tac gia: "+book2.getTacGia());
        System.out.println("ten nha xuat ban: "+book2.getNhaXuatBan());
        System.out.println("nam xuat ban: "+book2.getNamXuatBan());
        System.out.println("so trang: "+book2.getSoTrang());
        System.out.println("gia tien: "+book2.getGiaTien());
    }
}