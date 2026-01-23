package calculator5;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Calculator!");



        Calculator calculator = new Calculator();
        Scanner sc = new Scanner(System.in);



        double a = 0, b = 0;
        char opr = 0;
        String end = "";
        boolean running = true;



        while (!end.equals("exit")) {


            System.out.println("양의 정수를 입력하세요!");
            a = inpputNumber("첫번째", sc);

            System.out.println("기호를 입력하세요!");
            running = true;
            while (running) {
                opr = sc.next().charAt(0);
                if (opr == '+' || opr == '-' || opr == '*' || opr == '/') {
                    running = false;
                } else {
                    System.out.println("+, -, *, / 중 해당하는 연산자를 입력해주세요!");
                }
            }


            System.out.println("양의 정수를 입력하세요!");
            b = inpputNumber("두번째", sc);


            double result = calculator.caculator(a, opr, b);
            System.out.println("정답은 " + result + "입니다!");



            System.out.println(calculator.store(end, result));



            System.out.println("프로그램을 종료하시려면 exit을 입력하세요! 계속 하려면 아무 키나 입력하세요!");
            end = sc.next();
        }

    }





    public static double inpputNumber(String positiveInteger, Scanner sc) {
        boolean running = true;
        double result = 1;
        while (running) {
            try {
                result = sc.nextInt();
                if (result >= 0) {
                    running = false;
                } else {
                    System.out.println("음수는 입력할 수 없습니다. 다시 " + positiveInteger + " 값을 양수로 입력해주세요!");
                }
            } catch (InputMismatchException e) {
                System.out.println("숫자로 입력해주세요!");
            }
            sc.nextLine();
        }

        return result;
    }

}

