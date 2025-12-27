package BT_02;
import BT_02.Appointment;

import java.util.*;
import java.util.stream.Collectors;

public class AppointmentBusiness {
    private List<Appointment> appointments = new ArrayList<>();

    // Thêm lịch hẹn
    public void addAppointment(Scanner sc) {
        Appointment ap = new Appointment();
        ap.inputData(sc);

        boolean exists = appointments.stream()
                .anyMatch(a -> a.getAppointmentId().equalsIgnoreCase(ap.getAppointmentId()));

        if (exists) {
            System.out.println("Mã lịch hẹn đã tồn tại");
        } else {
            appointments.add(ap);
            System.out.println("Thêm lịch hẹn thành công");
        }
    }

    // Hiển thị danh sách (sắp xếp theo ngày)
    public void displayAppointments() {
        appointments.stream()
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .forEach(System.out::println);
    }

    // Tìm theo tên bệnh nhân
    public void searchByPatientName(String name) {
        List<Appointment> result = appointments.stream()
                .filter(a -> a.getPatientName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy");
        } else {
            result.forEach(System.out::println);
        }
    }

    // Cập nhật theo mã
    public void updateAppointment(String id, Scanner sc) {
        Optional<Appointment> opt = appointments.stream()
                .filter(a -> a.getAppointmentId().equalsIgnoreCase(id))
                .findFirst();

        opt.ifPresentOrElse(a -> {
            System.out.print("Tên bệnh nhân mới: ");
            a.setPatientName(sc.nextLine());

            System.out.print("SĐT mới: ");
            a.setPhoneNumber(sc.nextLine());

            System.out.print("Ngày hẹn mới (dd/MM/yyyy): ");
            a.setAppointmentDate(
                    java.time.LocalDate.parse(sc.nextLine(),
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"))
            );

            System.out.print("Bác sĩ mới: ");
            a.setDoctor(sc.nextLine());

            System.out.println("Cập nhật thành công");
        }, () -> System.out.println("Không tìm thấy mã lịch hẹn"));
    }

    // Xóa theo mã
    public void deleteAppointment(String id, Scanner sc) {
        Optional<Appointment> opt = appointments.stream()
                .filter(a -> a.getAppointmentId().equalsIgnoreCase(id))
                .findFirst();

        opt.ifPresentOrElse(a -> {
            System.out.print("Xác nhận xóa (Y/N): ");
            if (sc.nextLine().equalsIgnoreCase("Y")) {
                appointments.remove(a);
                System.out.println("Đã xóa");
            }
        }, () -> System.out.println("Không tìm thấy"));
    }

    // Thống kê
    public void statistics() {
        System.out.println("Tổng số lịch hẹn: " + appointments.size());

        Map<String, Long> byDoctor = appointments.stream()
                .collect(Collectors.groupingBy(
                        Appointment::getDoctor, Collectors.counting()
                ));

        byDoctor.forEach((k, v) ->
                System.out.println("Bác sĩ " + k + ": " + v + " lịch hẹn"));
    }
}
