package chapter2.capsulation.v2;

// 로보트를 걷게 만들자!
public class Robot {
    private boolean leftLeg;
    private boolean rightLeg;

    private boolean leftArm;
    private boolean rightArm;

    // ..... 속성이 10000개라고 가정했을 때 ..
    // 세터도 그렇게 만들 것
//
//    public void setLeftLeg(boolean leftLeg) {
//        this.leftLeg = leftLeg;
//    }
//
//    public void setRightLeg(boolean rightLeg) {
//        this.rightLeg = rightLeg;
//    }

    // 의미있는 세터
    public void walk(boolean power) {
        this.leftLeg = power;
        this.rightArm = power;
        this.rightLeg = power;
        this.leftArm = power;
    }
}
