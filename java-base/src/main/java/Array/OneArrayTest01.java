package Array;

/*
案例2：输出英文星期几
用一个数组，保存星期一到星期天的7个英语单词，从键盘输入1-7，显示对应的单词
{"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"}
 */
public class OneArrayTest01 {
    static void main(String[] args) {
        String[] week = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        String input = IO.readln("请输入数字（1-7）：");

        int day = Integer.parseInt(input);
        IO.println(week[day - 1]);

    }
}
