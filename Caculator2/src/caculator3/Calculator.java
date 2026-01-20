package caculator3;

import java.lang.reflect.Array;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Calculator {
    private void ArrayList() {
    }


    double results = 0;


    private double sum(double a, double b) {
        results = a + b;
        return results;
    }

    private double sub(double a, double b) {
        results = a - b;
        return results;
    }

    private double mul(double a, double b) {
        results = a * b;
        return results;
    }

    private double div(double a, double b) {
        results = a / b;
        return results;
    }

    ArrayList array = new ArrayList(3);

    {
        array.add(results);
        System.out.println("정답은 " + array + "입니다.");
    }

    public void getArray(double results) {
        this.results = results;
    }


}

