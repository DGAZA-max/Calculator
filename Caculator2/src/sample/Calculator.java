package sample;

import java.util.*;

public class Calculator {
    // private에 접근하는 것까지!????
    private final List<Double> results = new ArrayList<>();

    public Double caluculate(int num1, int num2, char operator){
        double result;

        switch (operator){
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if (num2 == 0) {
                    throw new ArithmeticException("0으로 나눌 수 없습니다");
                } else { // 네네! 헉 쓸 수 있는거였군용
                    result = num1 / num2;
                }
            } // 네!
            default -> throw new IllegalArgumentException("지원하지 않는 연산자 입니다");
        }
        // 네! 넹! 네! 넣어주기
        results.add(result);
        return result;
    }
    // 네네! 아하 값을 복사해오는 건가요?
    // 넵!    네넹!  네네!
    public List<Double> getResults(){
        return new ArrayList<>(results);
    }

    public void removeFirstResult(){ // 아하!네넨
        //results 사이즈 체큰
        // 만약 사이즈가 0 이면 삭제 할 값이 없음

        results.remove(0);   //
    }

}
