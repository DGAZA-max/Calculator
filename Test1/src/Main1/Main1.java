package Main1;

import java.util.ArrayList;
import java.util.List;

public class Main1 {
    public static void main(String[] args) {
        List<Integer> array = new ArrayList<>();
        array.add(34);
        array.add(56);
        array.add(242432);
        try {
            array.remove(34);
        } catch(RuntimeException e){
            System.out.println("에러발생");
        }
        System.out.println(array);
    }
}
