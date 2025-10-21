package chapter2.interfaceexample.study;

public class Main {
    public static void main(String[] args) {
        // 가전제품 객체 생성
        Tv tv = new Tv();
        AirConditioning airConditioning = new AirConditioning();
        ElectronicDevice electronicDevice = new ElectronicDevice();

        // 개별적으로 전원 켜기
        System.out.println("\uD83D\uDD0C  가전제품을 켭니다.");
        tv.turnOn();
        airConditioning.turnOn();
        electronicDevice.turnOn();

        // 추가 기능 사용
        tv.changeChannel();
        airConditioning.setTemperature();
        electronicDevice.setTime();

        // 개별적으로 전원 끄기
        System.out.println("\uD83D\uDD0C  가전제품을 끕니다.");
        tv.turnOff();
        airConditioning.turnOff();
        electronicDevice.turnOff();
    }
}
