package BT_02;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.regex.Pattern;
public class Appointment {
    private String appointmentId;     // 6 ký tự, không trùng
    private String patientName;        // 10–50 ký tự
    private String phoneNumber;        // SĐT VN
    private LocalDate appointmentDate; // dd/MM/yyyy
    private String doctor;             // <= 200 ký tự

    public Appointment() {
    }

    public Appointment(String appointmentId, String patientName,
                       String phoneNumber, LocalDate appointmentDate, String doctor) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.phoneNumber = phoneNumber;
        this.appointmentDate = appointmentDate;
        this.doctor = doctor;
    }

    // Getter & Setter
    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    // Nhập dữ liệu
    public void inputData(Scanner sc) {
        while (true) {
            System.out.print("Nhập mã lịch hẹn (6 ký tự): ");
            appointmentId = sc.nextLine();
            if (appointmentId.length() == 6) break;
            System.out.println("Mã phải đúng 6 ký tự");
        }

        while (true) {
            System.out.print("Nhập tên bệnh nhân: ");
            patientName = sc.nextLine();
            if (patientName.length() >= 10 && patientName.length() <= 50) break;
            System.out.println("Tên từ 10–50 ký tự");
        }

        while (true) {
            System.out.print("Nhập số điện thoại: ");
            phoneNumber = sc.nextLine();
            if (Pattern.matches("^(03|05|07|08|09)\\d{8}$", phoneNumber)) break;
            System.out.println("SĐT không hợp lệ");
        }

        while (true) {
            try {
                System.out.print("Nhập ngày hẹn (dd/MM/yyyy): ");
                appointmentDate = LocalDate.parse(
                        sc.nextLine(),
                        DateTimeFormatter.ofPattern("dd/MM/yyyy")
                );
                break;
            } catch (Exception e) {
                System.out.println("Sai định dạng ngày");
            }
        }

        while (true) {
            System.out.print("Nhập tên bác sĩ: ");
            doctor = sc.nextLine();
            if (doctor.length() <= 200) break;
            System.out.println("Tối đa 200 ký tự");
        }
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %s | Bệnh nhân: %s | SĐT: %s | Ngày hẹn: %s | Bác sĩ: %s",
                appointmentId, patientName, phoneNumber,
                appointmentDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                doctor
        );
    }
}
