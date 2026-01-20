package calculator2;

public class Calculator2 {




    void printSum(int num1, int num2){
        int sum = num1 + num2;
        System.out.println(sum);
    }
    void printSub(int num1, int num2){
        int sub = num1 - num2;
        System.out.println(sub);
    }
    void printMul(int num1, int num2){
        int mul = num1 * num2;
        System.out.println(mul);
    }
    void printDiv(double num1, double num2){
        double div = num1 / num2;
        if (num2 == 0){
            div = 0;
        }
        System.out.println(div);
        // 0 처리
    }

}
