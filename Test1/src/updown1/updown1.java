package updown1;

import java.util.Scanner;

public class updown1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = (int) (Math.random() * 100) + 1;
        int b = 0;


        System.out.println("업다운 게임입니다! 1~100 숫자 중에 정답을 맞춰주세요!");


        //변수명 변경 카멜케이스
        while (a != b) {
            try {
                b = Integer.parseInt(sc.nextLine());
                if (a < b) {
                    System.out.println("down");
                } else if (a > b) {
                    System.out.println(("up"));
                } else {
                    break;
                }
            } catch (Exception e) {
                System.out.println("잘못된 입력! 숫자를 입력해주세요!");
            }
        }

        System.out.println("딩동댕! 정답은 " + a + "입니다!");


    }
}
