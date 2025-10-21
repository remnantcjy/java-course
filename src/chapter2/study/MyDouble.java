package chapter2.study;

class MyDouble {
    private final double value;

    public MyDouble(double value) {
        this.value = value;
    }

    // 덧셈
    public MyDouble add(MyDouble other) {
        return new MyDouble(this.value + other.value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
