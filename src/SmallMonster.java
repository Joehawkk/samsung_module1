import java.util.Random;
import java.util.Scanner;

public class SmallMonster {

    private final int x, y;
    public static final String SYMBOL = "Мм";

    private final Random random = new Random();

    public SmallMonster(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public boolean giveTask(Scanner scanner) {
        int a = random.nextInt(21);
        int b = random.nextInt(21);

        int correctAnswer;
        String example;

        if (random.nextBoolean()) {
            correctAnswer = a + b;
            example = a + " + " + b + " = ?";
        } else {
            if (a < b) { int tmp = a; a = b; b = tmp; } // вычитание всегда >= 0
            correctAnswer = a - b;
            example = a + " - " + b + " = ?";
        }

        System.out.println();
        System.out.println(">>> Маленький монстр встал на пути!");
        System.out.println("    Реши пример и победи его:");
        System.out.println("    " + example);
        System.out.print("    Твой ответ: ");

        try {
            int userAnswer = Integer.parseInt(scanner.nextLine().trim());
            if (userAnswer == correctAnswer) {
                System.out.println("    Верно! Маленький монстр побеждён!");
                return true;
            } else {
                System.out.println("    Неверно! Правильный ответ: " + correctAnswer);
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("    Некорректный ввод — засчитывается неверный ответ.");
            return false;
        }
    }
}
