package chapter3.collection.study;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // 장바구니 상품: 양파, 사과, 생선, 두부
        // 기능 1: 상품 추가 - addProduct
        // 기능 2: 장바구니 목록 출력 - printCart
        // 기능 3: 상품 삭제 - removeProduct
        // 기능 4: 총 가격 계산 - calculateTotalPrice

        // 장바구니 생성
        ArrayList<String> shopping_cart = new ArrayList<>();
        shopping_cart.add("양파");
        shopping_cart.add("사과");
        shopping_cart.add("생선");
        shopping_cart.add("두부");

        // 장바구니 목록 출력
        System.out.println("장바구니 목록 = " + shopping_cart);

        // 상품 삭제
        shopping_cart.remove("생선");
        System.out.println("장바구니 목록 = " + shopping_cart);
    }
}
