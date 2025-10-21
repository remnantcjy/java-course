package session;

public class Hamster {
    // 속 - private 작성 !!!
    private String name;
    private double age;
    private boolean eatSncak;

    // 생성자의 특징
    // 1. 클래스와 이름이 동일하다.
    // 2. 반환 데이터 타입이 없다.
    // 3. 여러 개가 존재할 수 있다.
    public Hamster(String name, double age, boolean eatSnack) {
        this.name = name;
        this.age = age;
        this.eatSncak = eatSnack;
    }

    // 기
    public String getName() {
        return this.name;
    }

    public double getAge() {
        return this.age;
    }

    public boolean getEatSnack() {
        return this.eatSncak;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(double age) {
        this.age = age;
    }

    public void setEatSnack(boolean eatSncak) {
        this.eatSncak = eatSncak;
    }

    public void play() {
        System.out.println("\"" + this.name + "\"군 신나게 쳇바퀴에서 노는 중 \uD83D\uDC39\uD83D\uDC9B");
    }
}
