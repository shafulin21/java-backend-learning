package Catch;

import java.util.Scanner;

public class TestThrowsRuntimeException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("请输入第一个整数：");
            int a = input.nextInt();
            System.out.println("请输入第二个整数：");
            int b = input.nextInt();
            int result = divide(a, b);
            System.out.println(a + "/" + b + "=" + result);
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            input.close();

        }
    }

    public static int divide(int a, int b) throws ArithmeticException {
        return a / b;
    }
}
