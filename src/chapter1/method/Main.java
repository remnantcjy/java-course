package chapter1.method;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        // 1. 객체를 객체화 (소환)
        Calculator calculator = new Calculator();

        // 2. 메서드(함수)를 호출
        int result = calculator.sum(1, 2);
        System.out.println("result = " + result);


        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));


        int a = 1;

        bw.write(a);
        bw.flush();
    }
}
