package chapter2.interfaceexample.v1;

public class Bird implements Animal, Flyable{
    @Override
    public void fly() {
        System.out.println("날아랑 ~ ㅎㅎ");
    }


    @Override
    public void eat() {
        System.out.println("먹어랑 ~ ㅎㅎ");
    }

    void land() {}


    public static void main(String[] args) {
        Bird bird = new Bird();
        bird.fly();
        bird.eat();
    }
}
