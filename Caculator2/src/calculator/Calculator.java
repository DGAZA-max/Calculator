//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package calculator;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        System.out.println("Hello, Calculator!");
        Scanner sc = new Scanner(System.in);
        boolean keep = true;

        while(keep) {
            try {
                System.out.println("첫번째 값을 입력해주세요!");
                int num1 = sc.nextInt();
                if (num1 < 0) {
                    System.out.println("양수를 입력하세요.");
                    continue;
                }

                System.out.println("연산기호를 입력해주세요!");
                char Arithmetic = sc.next().charAt(0);
                System.out.println("두번째 값을 입력해주세요!");
                int num2 = sc.nextInt();
                if (num2 < 0) {
                    System.out.println("양수를 입력하세요.");
                    continue;
                }

                if (Arithmetic == '+') {
                    System.out.println("결과 값은 " + (num1 + num2) + "입니다.");
                } else if (Arithmetic == '-') {
                    System.out.println("결과 값은 " + (num1 - num2) + "입니다.");
                } else if (Arithmetic == '*') {
                    System.out.println("결과 값은 " + num1 * num2 + "입니다.");
                } else if (Arithmetic == '/') {
                    double Doubel1 = (double)num1 / (double)num2;
                    System.out.println("결과 값은 " + Doubel1 + "입니다.");
                } else {
                    System.out.println("정해진 연산이 아닙니다.");
                }
            } catch (Exception var8) {
                System.out.println("값을 잘못 입력하였습니다.");
            }

            sc.nextLine();
            System.out.println("프로그램을 종료하려면 exit를 입력하세요.(계속 하려면 아무 키나 누르세요)");
            String result = sc.next();
            if (result.equals("exit")) {
                System.out.println("계산을 종료합니다");
                keep = false;
                break;
            }
        }

    }
}
