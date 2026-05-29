import java.util.Scanner;

public class BigMonster extends Monster {

    private String image = "👹";
    public static final String SYMBOL = "Мб";

    // {максимальное число, количество попыток} для каждого уровня сложности
    private static final int[][] LEVEL_CONFIG = {
        {20,  7},
        {50,  5},
        {100, 3}
    };

    public BigMonster(int x, int y) {
        super(x, y);
    }

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() { return image; }

    @Override
    public void setImage(String image) { this.image = image; }

    public boolean giveTask(int difficulty, Scanner scanner) {
        int level = Math.max(1, Math.min(difficulty, 3));
        int maxNumber   = LEVEL_CONFIG[level - 1][0];
        int maxAttempts = LEVEL_CONFIG[level - 1][1];
        int secret = r.nextInt(maxNumber) + 1;

        System.out.println();
        System.out.println(">>> Большой монстр преградил путь!");
        System.out.println("    Я загадал число от 1 до " + maxNumber + ".");
        System.out.println("    У тебя " + maxAttempts + " попытки, чтобы угадать его.");
        System.out.println("    Сможешь? Ха-ха-ха...");
        System.out.println();

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.print("    Попытка " + attempt + "/" + maxAttempts + " — твоя догадка: ");
            try {
                int guess = Integer.parseInt(scanner.nextLine().trim());
                if (guess == secret) {
                    System.out.println("    Невероятно! Ты угадал! Монстр повержен!");
                    return true;
                }
                if (attempt < maxAttempts) {
                    System.out.println(guess < secret
                        ? "    Слишком мало! Моё число больше..."
                        : "    Слишком много! Моё число меньше...");
                }
            } catch (NumberFormatException e) {
                System.out.println("    Некорректный ввод — попытка потрачена зря.");
            }
        }

        System.out.println("    Попытки исчерпаны! Загаданное число было: " + secret + ". Монстр хохочет!");
        return false;
    }

    @Override
    public boolean taskMonster(int difficultGame) {
        System.out.println("Решите задачу:");
        if (difficultGame == 1) {
            return taskMonster();
        } else {
            int x = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int y = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int z = r.nextInt(100 * (difficultGame - 1), 100 * difficultGame);
            int trueAnswer = x * y - z;
            System.out.println("Реши пример: " + x + " * " + y + " - " + z + " = ?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            }
            System.out.println("Ты проиграл эту битву!");
            return false;
        }
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}
