
package ch05;

import java.util.Scanner;

// 완성본은 ch05.ScannerSolve.java로 작성하세요.
public class ScannerSolve {

    public static void main(String[] args) {

        // [문제 1] 이름, 국어 점수, 영어 점수 입력받기

        System.out.println("=== [문제 1] Scanner로 두 수의 합계와 평균 출력 ===");

        Scanner scanner = new Scanner(System.in);

        // 사용자 입력
        System.out.print("이름: ");
        String name = scanner.nextLine();

        System.out.print("국어 점수: ");
        int korean = scanner.nextInt();

        System.out.print("영어 점수: ");
        int english = scanner.nextInt();

        // 총점과 평균 계산
        int total = korean + english;
        double average = total / 2.0;

        // 결과 출력
        System.out.printf("%s님의 총점: %d, 평균: %.1f%n",
                name, total, average);

        scanner.close();
    }
}
