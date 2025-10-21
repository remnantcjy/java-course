package session;

/**
 *  고양이 설계도
 */

public class Cat {
    // 속
    private String name;
    private int age;
    private boolean isNeutering;

    // 생
    // 기본 생성자
//    Cat() {}
    // 생성자 3가지 특징
    // 1. 클래스와 이름이 같다.
    // 2. 반환 데이터 타입이 없다.
    // 3. 여러 개가 존재할 수 있다.
    Cat(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Cat(String name, int age, boolean isNeutering) {
        this.name = name;
        this.age = age;
        this.isNeutering = isNeutering;
    }


    // 기능
    // getter - 속성을 가져오는 기능
    public String getName() {
        return this.name;
    }

    // 게터 만들어보기
    public boolean getIsNeutering() {
        return this.isNeutering;
    }

    // setter - 속성을 설정하는 기능
    public void setNeutering(boolean isNeutering) {
        this.isNeutering = isNeutering;
    }


}
