package sample;

import java.util.Scanner;

public class App {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Calculator calculator = new Calculator();
        String exit = "";

        while(!exit.equals("exit")) { //네!
            System.out.println("첫 번째 숫자를 입력해 주세요 : ");
            int num1 = sc.nextInt();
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
           //  아! 엇 과제에서는 calculator에서 구현하라고 되어 있어서
            // 아하! 넵!
            double result = calculator.caluculate(num1, num2, operator);

            System.out.println("결과: " + result);
            System.out.println("현재 까지 저장된 결과물 : " + calculator.getResults());
            System.out.println("가장 먼저 저장된 결과를 삭제하시겠습니까? 1. 예  2. 아니오");
            int answer = sc.nextInt();
            if(answer == 1){
                //삭제를 위한로직을 불러와야 함 네!!
                calculator.removeFirstResult();
                System.out.println("가장 첫번째 기록이 삭제되었습니다.");
                System.out.println(calculator.getResults());
            }

            // 네! 아 근데 이 흐름을ㅎㅎㅎㅎㅎㅎㅎ
            // 흐름 짜는 거랑 문법에 맞춰 작성하는 것
            //

            System.out.println("종료를 하시려면 'exit'를 입력하시고, 계속 하려면 아무글자나 입력하세요.");
            exit = sc.next();
        }
        sc.close();
        System.out.println("계산 끗-! ");
    }
    // 넹! 시간 너무 빨라요ㅠㅠ
    // 넹!!
}



// 입력받을 스캐너 객체 생성
//Scanner sc = new Scanner(System.in);
// 첫 번째 값 입력
    // 음의 정수가 들어오면 x

// 연산자 입력
    // + - * / 만 취급
// 두 번째 값 입력
    // 음의 정수가 들어오면 x

// 연산자에 따라서 연산
    // + -> +
    // - -> -
    // * - *
    // / -> / 인데, 이 경우 두 번째 값은 0 이 되면 안됨


// 연산 결과 출력

// exit 입력하면 종료, 아니면 다시 첫번째 값 입력 받기
    // while 루프 조건 exit 로 가능 !