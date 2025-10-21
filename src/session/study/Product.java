package session.study;

import java.util.ArrayList;

public class Product {
    // 속
    private String name;    // 상품명
    private int price;      // 상품가격


    // 생성자의 특징
    // 1. 클래스랑 이름이 같다.
    // 2. 반환 데이터 타입이 없다.
    // 3. 여러 개가 존재할 수 있다.
    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    // 기
    public String getName() {
        return this.name;
    }

    public int getPrice() {
        return this.price;
    }

}
