package example1;

public class Main {

    int a;  // 객체변수 a

    void varTest(Main sample2) {
        sample2.a++;
    }

    public static void main(String[] args) {
        Main sample = new Main();
        sample.a = 1;
        sample.varTest(sample);
        System.out.println(sample.a);
    }
}

