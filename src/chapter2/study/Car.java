package chapter2.study;

public class Car {
    // 1. 속성
    String name;
    boolean start_up = false;   // 시동
    int speed = 10;     // 스피드
    String color = "red";


    // 2. 생성자
    Car(String name, boolean start_up, int speed, String color) {
        this.name = name;
        this.start_up = start_up;
        this.speed = speed;
        this.color = color;
    }


    // 3. 기능
    void drive() {
        System.out.println(color + "색 " + name + "자동차를 주행합니다.");
    }

    void accelerate() {
        System.out.println("속력은 " + speed + "입니다.");
    }

}
