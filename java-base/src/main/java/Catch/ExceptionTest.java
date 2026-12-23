package Catch;

public class ExceptionTest {
    public static void main(String[] args) {
        int result = test();
        System.out.println(result);

        test01();
    }

    public static int test() {
        int i = 100;
        try {
            return i;
        } finally {
            i++;
        }
    }

    public static void test01() {
        int i = 0;
        int k = 100;
        try {
            int o = k / i;
        } catch (ArithmeticException e) {
            System.out.println("被除数不能是0");
            System.out.println(e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("这是最终语句");
        }
    }
}
