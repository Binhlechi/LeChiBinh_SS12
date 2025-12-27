package ra.entity;

import java.util.Scanner;

public class Product {
    private static int AUTO_ID = 1;

    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
        this.productId = AUTO_ID++;
    }

    public Product(String productName, float price, String category, int quantity) {
        this.productId = AUTO_ID++;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    // getter / setter
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // input
    public void inputData(Scanner sc) {
        while (true) {
            System.out.print("Nhập tên sản phẩm (10-50 ký tự): ");
            productName = sc.nextLine();
            if (productName.length() >= 10 && productName.length() <= 50) break;
            System.out.println("Tên không hợp lệ!");
        }

        while (true) {
            System.out.print("Nhập giá (>0): ");
            price = Float.parseFloat(sc.nextLine());
            if (price > 0) break;
            System.out.println("Giá phải > 0!");
        }

        while (true) {
            System.out.print("Nhập danh mục (<=200 ký tự): ");
            category = sc.nextLine();
            if (category.length() <= 200) break;
            System.out.println("Danh mục quá dài!");
        }

        while (true) {
            System.out.print("Nhập số lượng tồn (>=0): ");
            quantity = Integer.parseInt(sc.nextLine());
            if (quantity >= 0) break;
            System.out.println("Số lượng phải >= 0!");
        }
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Tên: %s | Giá: %.2f | Danh mục: %s | SL: %d",
                productId, productName, price, category, quantity
        );
    }
}
