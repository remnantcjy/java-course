package session.study;

import chapter2.interfaceexample.Car;

public class Main {

    public static void main(String[] args) {
        // 양파, 사과, 생선, 두부
        Cart cart = new Cart();
        // 생성자 : 조립설명서
        // 상품 객체를 만들었으면 장바구니에 담아줘야지!
        Product onion = new Product("onion", 3000);
        Product apple = new Product("apple", 5000);
        Product fish = new Product("fish", 7000);
        Product dubu = new Product("dubu", 2000);

        cart.addProduct(onion);
        cart.addProduct(apple);
        cart.addProduct(fish);
        cart.addProduct(dubu);

        cart.printCart();
        cart.calculateTotalPrice();
    }
}
