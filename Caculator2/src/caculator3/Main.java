package caculator3;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exit = "";
//        exit.equals("string")   ->  "" -> "string"  -> true, false
        // 1번째 루프 에서 exit = "" <
        //      exit.equals("exit") = false
        // 2번째 루프에서 만약에 exit 를 입력했따.
        //    exit.equals("exit") -> true
        //    !exit.equals("exit") -> fals
        while(!exit.equals("exit")) { //네!
            System.out.println("첫 번째 숫자를 입력해 주세요 : ");
            int num1 = sc.nextInt();
            // 네!
            if (num1 < 0) {
                System.out.println("0을 포함한 양의 정수만 입력 가능합니다");
                continue;
            }

            System.out.println("연산자(+, -, *, /)를 입력해 주세요 : ");
            char operator = sc.next().charAt(0);

            System.out.println("두 번째 숫자를 입력해 주세요 : ");
            int num2 = sc.nextInt();

            if (num2 < 0) {
                System.out.println("0을 포함한 양의 정수만 입력 가능합니다");
                continue;
            }
//엇 잠시만용! 화면이 안 따라가져섴ㅋㅋㅋㅋㅋ 네! 네네
            double result = 0;

            switch (operator) {
                case '+' -> result = num1 + num2;
                case '-' -> result = num1 - num2;
                case '*' -> result = num1 * num2;
                case '/' -> {
                    if (num2 == 0) {
                        System.out.println("0으로 나눌 수 없습니다");
                        continue;
                    } else { // 네!
                        result = num1 / num2;
                    }
                }

                default -> { //네!
                    System.out.println("지원하지 않는 연산자입니다.");
                    continue;
                }
            }

            System.out.println("결과: " + result);
            System.out.println("종료를 하시려면 'exit'를 입력하시고, 계속 하려면 아무글자나 입력하세요.");
            exit = sc.next();
        }  // 넵! 네네! 아뇽! 저는 while을 다르게 잡았어요!
        sc.close();
        System.out.println("계산 끗-! ");


        // 아항!
        // 네네 넹!
//        Calculator calculator = new Calculator();
//        double a = 0, b = 0;
//              네네 네!
//
//        while (a >= 0 && b >= 0) {
//            System.out.print("첫 번째 숫자를 입력하세요: \n");
//            a = sc.nextInt();
//
//            System.out.println("연산 기호를 입력해주세요: ");
//            char opr = sc.next().charAt(0);
//
//            System.out.print("두 번째 숫자를 입력하세요: \n");
//            b = sc.nextInt();
//
//// 넹!ㅠㅜㅠㅠ처음 할 때 스텝1 구현만 생각했더니 넵넵 넵!
        // 아 그걸 다 짠 후에 생각해서
        // 다시 해야 하겠더라구요
        // ㅋㅋㅋㅋㅋㅋㅋㅋㅋ
        // 넵!
        // 네! 넹!! 혹시 마우스가

//            switch (opr) {
//                case '+':
//                    calculator.getArray();
//                    break;
//                case '-':
//                    calculator.sub(a, b);
//                    break;
//                case '*':
//                    calculator.mul(a, b);
//                    break;
//                case '/':
//                    calculator.div(a, b);
//                    break;
//                default:
//                    System.out.println("계산할 수 없는 연산입니다.");
//            }
//
//
//            System.out.println("더 계산하시겠습니까? (exit 입력 시 종료)");
//            String exit = sc.next();
//            if (exit.equals("exit")) {
//                System.out.println("종료");
//                break;
//            } else {
//                System.out.println("다시 계산을 시작합니다.");
//            }
//
//        }


    }


}

