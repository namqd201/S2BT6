import java.util.Scanner;

public class bt6 {

    public static boolean isArmstrong(int num) {
        int original = num;
        int k = countDigits(num);
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += intPow(digit, k);
            if (sum > original) return false;
            num /= 10;
        }

        return sum == original;
    }

    public static int countDigits(int num) {
        int cnt = 0;
        while (num > 0) {
            cnt++;
            num /= 10;
        }
        return cnt;
    }

    public static int intPow(int a, int b) {
        int result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N;

        while (true) {
            System.out.print("Nhập số nguyên dương N: ");
            if (scanner.hasNextInt()) {
                N = scanner.nextInt();
                if (N > 0) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("Số nhập vào không hợp lệ. Vui lòng nhập lại (N phải là số nguyên dương)!");
        }

        System.out.println("Các số Armstrong (nguyên dương) từ 1 đến " + N + " là:");

        for (int num = 1; num <= N; num++) {
            if (isArmstrong(num)) {
                System.out.print(num + " ");
            }
        }
    }
}
