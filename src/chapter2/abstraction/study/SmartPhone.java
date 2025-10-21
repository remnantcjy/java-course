package chapter2.abstraction.study;

public class SmartPhone implements Phone {

    @Override
    public void call() {
        System.out.println("전화를 겁니다.");
    }

    @Override
    public void takePhoto() {
        System.out.println("사진을 찍습니다.");
    }

    @Override
    public void turnOn() {
        System.out.println("전원을 킵니다.");
    }

    @Override
    public void turnOff() {
        System.out.println("전원을 끕니다.");
    }

    public void snsApp() {
        System.out.println("SNS 앱 사용중입니다.");
    }
}
