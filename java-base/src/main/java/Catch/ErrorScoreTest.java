package Catch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ErrorScoreTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("输入成绩：");
        try {
            int score = input.nextInt();
            int validScore = checkScore(score);
            System.out.println("录入成绩:" + validScore);
        } catch (ErrorScoreException e) {
            e.printStackTrace();
        } catch (InputMismatchException e) {
            System.out.println("请输入整数");

        }
        finally {
            input.close();
        }

    }

    private static int checkScore(int score) throws ErrorScoreException {
        if (score > 100 || score < 0) {
            throw new ErrorScoreException("成绩无效:" + score);
        }
        return score;
    }
}
