package bt03;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nhân viên: ");
        int n = Integer.parseInt(sc.nextLine());
        DecimalFormat df = new DecimalFormat("#,###");
        Employee[] e = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("===THÔNG TIN NHÂN VIÊN===");
            System.out.println("1. Nhân viên bán thời gian");
            System.out.println("2. Nhân viên chính thức");
            System.out.print("Lựa chọn của bạn: ");
            boolean validChoice = false;
            while (!validChoice) {

                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Nhập thông tin nhân viên part-time:");
                        System.out.print("id: ");
                        int id1 = Integer.parseInt(sc.nextLine());
                        System.out.print("name: ");
                        String name1 = sc.nextLine();
                        System.out.print("working hours: ");
                        int workingHours = Integer.parseInt(sc.nextLine());
                        e[i] = new PartTimeEmployee(id1, name1, workingHours);
                        validChoice = true;
                        break;
                    case 2:
                        System.out.println("Nhập thông tin nhân viên chính thức:");
                        System.out.print("id: ");
                        int id2 = Integer.parseInt(sc.nextLine());
                        System.out.print("name: ");
                        String name2 = sc.nextLine();
                        System.out.print("salary: ");
                        double salary2 = Double.parseDouble(sc.nextLine());
                        e[i] = new FullTimeEmployee(id2, name2, salary2);
                        validChoice = true;
                        break;
                    default:
                        System.out.print("Nhập lại: ");
                }
            }
        }
        for (Employee e1 : e) {
            e1.showInfo();
            System.out.println("Lương tháng này: " + df.format((e1.calculateSalary())) + " VND");
            if (e1 instanceof BonusEligible) {
                double bonusAmount = ((BonusEligible) e1).calculateBonus(e1.calculateSalary());
                System.out.println("Tiền thưởng: " + df.format(bonusAmount) + " VND");
            }
            else {
                System.out.println("Không có thưởng!");
            }
        }
    }
}