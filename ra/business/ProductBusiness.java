package ra.business;

import ra.entity.Product;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductBusiness {
    private ArrayList<Product> productList = new ArrayList<>();

    public void addProduct(Scanner sc) {
        Product p = new Product();
        p.inputData(sc);

        // check trùng tên
        for (Product item : productList) {
            if (item.getProductName().equalsIgnoreCase(p.getProductName())) {
                System.out.println("Tên sản phẩm đã tồn tại!");
                return;
            }
        }

        productList.add(p);
        System.out.println("Thêm sản phẩm thành công!");
    }

    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        productList.forEach(System.out::println);
    }

    public void updateProduct(Scanner sc) {
        System.out.print("Nhập mã sản phẩm cần cập nhật: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Product p : productList) {
            if (p.getProductId() == id) {
                System.out.print("Tên mới: ");
                p.setProductName(sc.nextLine());

                System.out.print("Giá mới: ");
                p.setPrice(Float.parseFloat(sc.nextLine()));

                System.out.print("Danh mục mới: ");
                p.setCategory(sc.nextLine());

                System.out.print("Số lượng mới: ");
                p.setQuantity(Integer.parseInt(sc.nextLine()));

                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    public void deleteProduct(Scanner sc) {
        System.out.print("Nhập mã sản phẩm cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Product p : productList) {
            if (p.getProductId() == id) {
                productList.remove(p);
                System.out.println("Xóa thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    public void searchByName(Scanner sc) {
        System.out.print("Nhập từ khóa: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;
        for (Product p : productList) {
            if (p.getProductName().toLowerCase().contains(key)) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) System.out.println("Không có sản phẩm phù hợp!");
    }

    public void sortByPriceAsc() {
        productList.sort((a, b) -> Float.compare(a.getPrice(), b.getPrice()));
        System.out.println("Đã sắp xếp theo giá tăng dần!");
    }

    public void sortByQuantityDesc() {
        productList.sort((a, b) -> b.getQuantity() - a.getQuantity());
        System.out.println("Đã sắp xếp theo số lượng giảm dần!");
    }
}

