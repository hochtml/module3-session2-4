import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = 0;

        while (true) {
            System.out.print("Nhập tuổi của bạn: ");

            if (sc.hasNextInt()) {   // kiểm tra có phải số nguyên không
                age = sc.nextInt();

                if (age > 0) {
                    break;  // đúng thì thoát vòng lặp
                } else {
                    System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
                }
            } else {
                System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
                sc.next(); // bỏ dữ liệu sai
            }
        }

        System.out.println("Tuổi của bạn là " + age + " !");
    }
}