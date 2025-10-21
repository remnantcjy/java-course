package chapter2.staticexample;

public class Person {

    // 인스턴스 변수
    static String name;

    // static 변수 - 공용으로 사용하는 변수
    static int population = 0;

    Person() {
        population++;
    }

    // 인스턴스 메서드
    void printName() {
        System.out.println("제 이름은 " + this.name + "입니다.");
    }

    // static 메서드 - 공용으로 사용하는 기능 (함수)
    static void printPopulation() {
        System.out.println("현재 인구 수: " + population);
    }
}
