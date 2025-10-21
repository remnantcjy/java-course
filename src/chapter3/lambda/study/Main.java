package chapter3.lambda.study;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>(List.of(1, 2, 3, 4, 5));

        // filter: 익명 객체로 구현
        Predicate<Integer> predicate = new Predicate<>() {
            @Override
            public boolean test(Integer integer) {
                return (integer % 2) == 0;
            }
        };

        // filter: 람다로 구현
        Predicate<Integer> predicateLambda = integer -> (integer % 2) == 0;

        // filter 활용
        List<Integer> filteredArr = arr.stream()
                .filter(x -> x % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("filteredArr = " + filteredArr);
    }
}
