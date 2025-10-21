package chapter3.study;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CampService campService = new CampService();

        System.out.print("캠프에서 찾고 싶은 수강생의 이름을 입력하세요: ");
        String name = sc.nextLine();

        // 캠프에서 수강생 찾기
        Optional<Student> studentOptional = campService.findStudentByName(name);
        if (studentOptional.isPresent()) {
            System.out.println("수강생의 이름은 " + studentOptional.get().getName() + "입니다.");
        } else {
            System.out.println("해당 수강생은 캠프에 존재하지 않습니다.");
        }
    }
}
