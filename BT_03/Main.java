package BT_03;
import BT_03.OrderBusiness;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderBusiness business = new OrderBusiness();
        int choice;

        do {
            System.out.println("\n*************** QUẢN LÝ ĐƠN HÀNG ***************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Hiển thị danh sách đơn hàng");
            System.out.println("3. Cập nhật trạng thái đơn hàng");
            System.out.println("4. Xóa đơn hàng");
            System.out.println("5. Tìm kiếm theo tên khách hàng");
            System.out.println("6. Thống kê tổng số đơn hàng");
            System.out.println("7. Thống kê doanh thu Delivered");
            System.out.println("8. Thống kê số lượng theo trạng thái");
            System.out.println("9. Tìm đơn hàng giá trị lớn nhất");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    business.addOrder(sc);
                    break;
                case 2:
                    business.displayOrders();
                    break;
                case 3:
                    System.out.print("Nhập mã đơn hàng: ");
                    business.updateStatus(Integer.parseInt(sc.nextLine()));
                    break;
                case 4:
                    System.out.print("Nhập mã đơn hàng: ");
                    business.deleteOrder(Integer.parseInt(sc.nextLine()));
                    break;
                case 5:
                    System.out.print("Nhập tên khách hàng: ");
                    business.searchByCustomer(sc.nextLine());
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                    business.statistics();
                    break;
                case 0:
                    System.out.println("Thoát ");
                    break;
                default:
                    System.out.println("Sai lựa chọn ");
            }
        } while (choice != 0);
    }
}