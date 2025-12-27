package BT_03;
import BT_03.Order;
import BT_03.OrderStatus;

import java.util.*;
import java.util.stream.Collectors;

public class OrderBusiness {

    private List<Order> orders = new ArrayList<>();

    // Thêm đơn hàng
    public void addOrder(Scanner sc) {
        Order order = new Order();
        order.inputData(sc);
        orders.add(order);
        System.out.println("Thêm đơn hàng thành công");
    }

    // Hiển thị danh sách (giảm dần theo giá trị)
    public void displayOrders() {
        orders.stream()
                .sorted(Comparator.comparing(Order::getOrderAmount).reversed())
                .forEach(System.out::println);
    }

    // Cập nhật trạng thái
    public void updateStatus(int id) {
        Optional<Order> opt = orders.stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst();

        opt.ifPresentOrElse(o -> {
            if (o.getStatus() == OrderStatus.PENDING) {
                o.setStatus(OrderStatus.SHIPPED);
                System.out.println("Pending → Shipped");
            } else if (o.getStatus() == OrderStatus.SHIPPED) {
                o.setStatus(OrderStatus.DELIVERED);
                System.out.println("Shipped → Delivered");
            } else {
                System.out.println("Đơn đã Delivered, không thể cập nhật");
            }
        }, () -> System.out.println("Không tìm thấy đơn hàng"));
    }

    // Xóa đơn hàng
    public void deleteOrder(int id) {
        Optional<Order> opt = orders.stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst();

        opt.ifPresentOrElse(o -> {
            if (o.getStatus() == OrderStatus.PENDING) {
                orders.remove(o);
                System.out.println("🗑Đã xóa đơn hàng");
            } else {
                System.out.println("Chỉ xóa được đơn Pending");
            }
        }, () -> System.out.println("Không tìm thấy đơn hàng"));
    }

    // Tìm theo tên khách hàng
    public void searchByCustomer(String name) {
        List<Order> result = orders.stream()
                .filter(o -> o.getCustomerName().toLowerCase()
                        .contains(name.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy");
        } else {
            result.forEach(System.out::println);
        }
    }

    // Thống kê
    public void statistics() {
        System.out.println("Tổng số đơn hàng: " + orders.size());

        double revenue = orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getOrderAmount)
                .sum();
        System.out.println("Tổng doanh thu (Delivered): " + revenue);

        Map<OrderStatus, Long> byStatus = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getStatus, Collectors.counting()
                ));
        byStatus.forEach((k, v) ->
                System.out.println(k + ": " + v + " đơn"));

        orders.stream()
                .max(Comparator.comparing(Order::getOrderAmount))
                .ifPresent(o ->
                        System.out.println("Đơn hàng giá trị lớn nhất: " + o));
    }
}
