package chapter3.generic;

public class GenericBox<T> {
    // 속
    private T item;

    // 생
    public GenericBox(T item) {
        this.item = item;
    }

    // 기
    public T getItem() {
        return this.item;
    }

    // 일반 메서드
    public void printItem(T item) {
        System.out.println(item);
    }

    // 제네릭 메서드 - 클래스의 타입과는 별개로 독립적인 타입 매개변수를 가지기에
    // 인스턴스 생성시에 선언했던 자료형이 영향을 주지 않음
    // 타입소거 후에도 다운캐스팅 코드가 들어가지 않고
    // Object로 변경되고 끝임, 그래서 다양한 타입들이 들어올 수 있음
    public <S> void printBoxItem(S item) {
        System.out.println(item);
    }

}
