package session.study;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    // 속
    private List<Product> cart = new ArrayList<>();

    // 생성자의 특징
    // 1. 클래스 이름과 동일하다
    // 2. 반환 데이터 타입이 없다.
    // 3. 여러 개가 존재할 수 있다.

    // 기
    // 기능 1: 상품 추가 addProduct
    public void addProduct(Product product) {
        cart.add(product);
        System.out.println(product.getName() + "가 장바구니에 추가되었습니다.");
    }


    // 기능 2: 장바구니 목록 출력 printCart
    public void printCart() {
        System.out.println("-------장바구니 목록-------");
        if (cart.isEmpty()) {
            System.out.println("장바구니가 비어 있습니다.");
        } else {
            for (Product product : cart) {
                System.out.println(product.getName() + " : " + product.getPrice());
            }
        }
    }

    // 기능 3: 상품 삭제 removeProduct
    public void removeProduct(String removeProductName) {
        if (cart.isEmpty()) {
            System.out.println("장바구니가 비어있습니다.");
        } else {

        }
    }

    // 기능 4: 총 가격 계산 calculateTotalPrice
    public void calculateTotalPrice() {
        int sum = 0;
        for (Product product : cart) {
            sum += product.getPrice();
        }
        System.out.println("장바구니의 총 금액은 " + sum + "입니다.");
    }

}
