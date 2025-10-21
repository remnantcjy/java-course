package chapter2.study;

public class PrimitiveVsWrapper {
    public static void main(String[] args) {
        int iteration = 10_000_000; // 1000만번 반복

        // 기본형
        long startTime1 = System.nanoTime();
        double sum1 = 0.0;
        for(int i=0; i<iteration; i++) {
            sum1 += i * 1.1;
        }
        long endTime1 = System.nanoTime();
        long primitiveTime = endTime1 - startTime1;
        System.out.println("기본형 (double) 연산 시간: " + primitiveTime + "ns");

        // 래퍼형 - MyDouble 연산
        long startTime2 = System.nanoTime();
        MyDouble sum2 = new MyDouble(0.0);
        for(int i=0; i<iteration; i++) {
            sum2 = sum2.add(new MyDouble(i * 1.1));
        }
        long endTime2 = System.nanoTime();
        long wrapperTime = endTime2 - startTime2;
        System.out.println("MyDouble 클래스 연산 시간: " + wrapperTime + "ns");
        System.out.println("MyDouble vs double 성능 차이 : " + (double)wrapperTime/primitiveTime);
    }
}
