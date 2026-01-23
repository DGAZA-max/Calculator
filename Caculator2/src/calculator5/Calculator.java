package calculator5;

import java.util.*;

public class Calculator {
    Scanner sc = new Scanner(System.in);
    private List<Double> calculateStore = new ArrayList<>();

    public double caculator(double a, char opr, double b) {
        double result = 0;
        switch (opr) {
            case '+' -> result = a + b;
            case '-' -> result = a - b;
            case '*' -> result = a * b;
            case '/' -> {
                if (b == 0) throw new ArithmeticException("분모에 0을 넣을 수 없습니다!");
                else {
                    result = a / b;
                }
            }
            default -> System.out.println("실행 가능한 연산이 아닙니다.");
        }
        return result;
    }






    public String store(String end, double result) {


        calculateStore.add(result);
        boolean running = true;

        System.out.println("계산 결과를 조회 하거나 삭제 하시겠습니까?(조회 : 1, 삭제 : 2, 건너뛰기 : 3)");
        end = sc.next();

        while (running != false) {
            if (end.equals("1")) {
                if (calculateStore.size() > 3) {
                    calculateStore.remove(0);
                }
                System.out.println(calculateStore);
                System.out.println("계산 결과를 다시 조회 하거나 삭제 하시겠습니까?(조회 : 1, 삭제 : 2, 건너뛰기 : 3)");
                end = sc.next();
            } else if (end.equals("2")) {
                calculateStore.clear();
                System.out.println("삭제 되었습니다! 다시 계산을 시작하시겠습니까?(조회 : 1, 삭제 : 2, 건너뛰기 : 3)");
                end = sc.next();
            } else if (end.equals("3")) {
                running = false;
            } else {
                System.out.println("1, 2, 3번 중에 다시 입력해주세요!");
                end = sc.next();
            }
        }
        return "결과 조회를 마칩니다.";
    }

}


