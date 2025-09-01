import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            PasswordChecker checker = new PasswordChecker();

            System.out.print("Введите минимальную длину пароля: ");
            int minLength = Integer.parseInt(sc.nextLine());
            checker.setMinLength(minLength);

            System.out.print("Введите макс. допустимое число повторений символа подряд: ");
            int maxRepeats = Integer.parseInt(sc.nextLine());
            checker.setMaxRepeats(maxRepeats);

            while (true) {
                System.out.print("Введите пароль или end: ");
                String password = sc.nextLine();
                if (password.equals("end")) {
                    break;
                }
                if (checker.verify(password)) {
                    System.out.println("Подходит!");
                } else {
                    System.out.println("Не подходит!");
                }
            }

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Программа завершена");
        }
    }
}