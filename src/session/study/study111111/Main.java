package session.study.study111111;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num1 = Integer.parseInt(br.readLine());

        int a = 3;
        Integer b = a; // 업캐스팅 자식 -> 부모
        System.out.println("b = " + b.toString());

        // 문자열로 변환
        if (b.toString().equals("3")) {
            System.out.println("정답");
        } else {
            System.out.println("틀림");
        }
    }
}
