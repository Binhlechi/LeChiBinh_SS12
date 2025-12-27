package BT_03;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Order {
    private static int AUTO_ID = 1;

    private int orderId;
    private String customerName;
    private String phoneNumber;
    private String address;
    private float orderAmount;
    private OrderStatus status;

    public Order() {
        this.orderId = AUTO_ID++;
        this.status = OrderStatus.PENDING;
    }

    public Order(int orderId, String customerName, String phoneNumber,
                 String address, float orderAmount, OrderStatus status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.orderAmount = orderAmount;
        this.status = status;
    }

    // Getter & Setter
    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public float getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(float orderAmount) {
        this.orderAmount = orderAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    // Nhập dữ liệu
    public void inputData(Scanner sc) {
        while (true) {
            System.out.print("Nhập tên khách hàng: ");
            customerName = sc.nextLine();
            if (customerName.length() >= 6 && customerName.length() <= 100) break;
            System.out.println("Tên từ 6–100 ký tự");
        }

        while (true) {
            System.out.print("Nhập số điện thoại: ");
            phoneNumber = sc.nextLine();
            if (Pattern.matches("^(03|05|07|08|09)\\d{8}$", phoneNumber)) break;
            System.out.println("SĐT không hợp lệ");
        }

        while (true) {
            System.out.print("Nhập địa chỉ giao hàng: ");
            address = sc.nextLine();
            if (!address.trim().isEmpty()) break;
            System.out.println("Địa chỉ không được trống");
        }

        while (true) {
            System.out.print("Nhập giá trị đơn hàng: ");
            try {
                orderAmount = Float.parseFloat(sc.nextLine());
                if (orderAmount > 0) break;
            } catch (Exception ignored) {
            }
            System.out.println("Giá trị phải > 0");
        }
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | KH: %s | SĐT: %s | Địa chỉ: %s | Giá trị: %.2f | Trạng thái: %s",
                orderId, customerName, phoneNumber, address, orderAmount, status
        );
    }
}
