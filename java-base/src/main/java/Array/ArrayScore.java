package Array;

/**
 * ClassName: Array.ArrayScore
 * Package: PACKAGE_NAME
 * Description:分析以下需求，并用代码实现：
 * （1）在编程竞赛中，有10位评委为参赛的选手打分，分数分别为：5，4，6，8，9，0，1，2，7，3
 * （2）求选手的最后得分（去掉一个最高分和一个最低分后其余8位评委打分的平均值）
 *
 * @author ayp
 * @version 1.0
 * @since 2026/12/10 10:53
 */
public class ArrayScore {
    public static void main(String[] args) {
        int[] score={5,4,6,8,9,0,1,2,7,3};
        // 找到最大值和最小值
        int max=0;
        int min=0;
        for(int i=0;i<score.length;i++){
            if(score[i]>max){
                max=score[i];
            }
            if(score[i]<min){
                min=score[i];
            }
        }
        System.out.println(max);
        System.out.println(min);
    }
}
