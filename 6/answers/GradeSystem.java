import java.util.Scanner;

public class GradeSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть оцінку від 0 до 100: ");
        int grade = scanner.nextInt();

        if (grade >= 90 && grade <= 100) {
            System.out.println("Буквенна оцінка: A");
        } else if (grade >= 80) {
            System.out.println("Буквенна оцінка: B");
        } else if (grade >= 70) {
            System.out.println("Буквенна оцінка: C");
        } else if (grade >= 60) {
            System.out.println("Буквенна оцінка: D");
        } else if (grade >= 0) {
            System.out.println("Буквенна оцінка: F");
        } else {
            System.out.println("Некоректна оцінка!");
        }
    }
}