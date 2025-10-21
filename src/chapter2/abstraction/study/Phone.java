package chapter2.abstraction.study;

public interface Phone extends Device {
    void call();    // 모든 핸드폰은 전화를 걸 수 있습니다.
    void takePhoto();   // 모든 핸드폰은 사진을 찍을 수 있다.
}
