package calculator2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator2 calculator2 = new Calculator2();

        int num1 = 0, num2 = 0;
        char opr = '1';
        boolean keep = true;
        boolean keep2 = true;


        //Num, num 카멜케이스
        //keep = true는 true를 쓰는 것과 다를 게 없다.
        //while을 써준 것마다 keep을 써줘야 함.
        //false를 설정했을 때 keep이 있는 곳이 한번에 바뀌지 않게
        //맨 위 속성에 기본 값을 설정해주어야 함. 안 그러면 switch문 조건에서 사용할 수 없음
        //
        // void printDiv(double num1, double num2){
        //        double div = num1 / num2;
        //        if (num2 == 0){
        //            div = 0;
        //        }
        while (keep2) {
            try {
                while (keep) {
                    System.out.print("첫번째 값을 입력하세요.");
                    num1 = sc.nextInt();
                    if (num1 < 0) {
                        System.out.println("양의 정수를 입력하세요");
                    } else {
                        break;
                    }
                }
                while (keep) {
                    System.out.print("연산 기호를 입력하세요.");
                    opr = sc.next().charAt(0);
                    if (opr == '+' || opr == '-' || opr == '*' || opr == '/') {
                        break;
                    } else {
                        System.out.println("+, -, *, /중에 다시 입력하세요");
                    }
                }
                while (keep) {
                    System.out.print("두번째 값을 입력하세요.");
                    num2 = sc.nextInt();
                    if (num2 < 0) {
                        System.out.println("양의 정수를 입력하세요");
                    } else {
                        break;
                    }
                }


                switch (opr) {
                    case '+':
                        calculator2.printSum(num1, num2);
                        break;
                    case '-':
                        calculator2.printSub(num1, num2);
                        break;
                    case '*':
                        calculator2.printMul(num1, num2);
                        break;
                    case '/':
                        calculator2.printDiv(num1, num2);
                        break;
                    default:
                        System.out.println("오류입니다. 다시 입력해주세요.");
                }
            } catch (Exception e) {
                System.out.println("값을 잘못 입력하였습니다.");
            }

            sc.nextLine();
            System.out.println("프로그램을 종료하려면 exit를 입력하세요.(계속 하려면 아무 키나 누르세요)");
            String result = sc.next();
            if (result.equals("exit")) {
                System.out.println("계산을 종료합니다");
                keep = false;
            }
        }
    }
}
