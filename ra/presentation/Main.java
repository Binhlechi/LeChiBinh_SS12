package ra.presentation;

import ra.business.ProductBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductBusiness pb = new ProductBusiness();
        int choice;

        do {
            System.out.println("\n*************** QUẢN LÝ SẢN PHẨM ***************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm theo mã");
            System.out.println("4. Xóa sản phẩm theo mã");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp theo giá tăng dần");
            System.out.println("7. Sắp xếp theo số lượng giảm dần");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    pb.addProduct(sc);
                    break;
                case 2:
                    pb.displayProducts();
                    break;
                case 3:
                    pb.updateProduct(sc);
                    break;
                case 4:
                    pb.deleteProduct(sc);
                    break;
                case 5:
                    pb.searchByName(sc);
                    break;
                case 6:
                    pb.sortByPriceAsc();
                    pb.displayProducts();
                    break;
                case 7:
                    pb.sortByQuantityDesc();
                    pb.displayProducts();
                    break;
                case 8:
                    System.out.println("Thoát chương trình 👋");
                    break;
                default:
                    System.out.println("Chọn sai rồi cu!");
            }
        } while (choice != 8);
    }
}

