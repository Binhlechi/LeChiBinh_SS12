package BT_02;
import BT_02.AppointmentBusiness;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AppointmentBusiness business = new AppointmentBusiness();
        int choice;

        do {
            System.out.println("\n************** QUẢN LÝ LỊCH HẸN **************");
            System.out.println("1. Thêm lịch hẹn");
            System.out.println("2. Hiển thị danh sách lịch hẹn");
            System.out.println("3. Tìm kiếm theo tên bệnh nhân");
            System.out.println("4. Cập nhật theo mã lịch hẹn");
            System.out.println("5. Xóa lịch hẹn");
            System.out.println("6. Thống kê");
            System.out.println("7. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    business.addAppointment(sc);
                    break;
                case 2:
                    business.displayAppointments();
                    break;
                case 3:
                    System.out.print("Nhập tên bệnh nhân: ");
                    business.searchByPatientName(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Nhập mã lịch hẹn: ");
                    business.updateAppointment(sc.nextLine(), sc);
                    break;
                case 5:
                    System.out.print("Nhập mã lịch hẹn: ");
                    business.deleteAppointment(sc.nextLine(), sc);
                    break;
                case 6:
                    business.statistics();
                    break;
                case 7:
                    System.out.println("Bye");
                    break;
                default:
                    System.out.println("Sai lựa chọn");
            }
        } while (choice != 7);
    }
}
