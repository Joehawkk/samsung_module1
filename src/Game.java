import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// Y идёт снизу вверх (Y=1 — нижняя строка, Y=5 — верхняя),
// а в массиве наоборот: board[0] — верх. Поэтому row = SIZE - Y.
public class Game {

    private static final int NUM_SMALL_MONSTERS = 2;
    private static final int NUM_BIG_MONSTERS   = 2;

    private final Board board             = new Board();
    private final Scanner scanner         = new Scanner(System.in);
    private final Random random           = new Random();
    private final List<SmallMonster> smallMonsters = new ArrayList<>();
    private final List<BigMonster>   bigMonsters   = new ArrayList<>();

    private Hero hero;
    private int castleCol, castleRow;
    private int difficulty;

    public static void main(String[] args) {
        new Game().start();
    }

    private void start() {
        printWelcome();

        System.out.print("Готов начать игру? (1 = Да,  2 = Нет): ");
        String answer = scanner.nextLine().trim();

        if (!answer.equals("1")) {
            System.out.println("Жаль! Возвращайся, когда будешь готов. До встречи!");
            return;
        }

        chooseDifficulty();
        generateElements();
        gameLoop();
    }

    private void printWelcome() {
        System.out.println("============================================");
        System.out.println("     ДОБРО ПОЖАЛОВАТЬ В ИГРУ-КВЕСТ!        ");
        System.out.println("============================================");
        System.out.println("Цель: доберись до Замка, побеждая монстров.");
        System.out.println();
        System.out.println("Обозначения на поле:");
        System.out.println("  Гг  = Главный герой (ты)");
        System.out.println("  З   = Замок (цель)");
        System.out.println("  Мм  = Маленький монстр  (легкое задание)");
        System.out.println("  Мб  = Большой монстр    (сложное задание)");
        System.out.println("  __  = Пустая клетка");
        System.out.println();
        System.out.println("Управление:");
        System.out.println("  Каждый ход вводи X (столбец 1-5) и Y (строка 1-5).");
        System.out.println("  Ходить можно только на 1 клетку по горизонтали");
        System.out.println("  или вертикали. Диагональ запрещена.");
        System.out.println();
        System.out.println("Жизни: у тебя 3 жизни.");
        System.out.println("  Неверный ответ монстру = -1 жизнь.");
        System.out.println("  Победив монстра, ты занимаешь его клетку.");
        System.out.println("============================================");
        System.out.println();
    }

    private void chooseDifficulty() {
        System.out.println("Выбери уровень сложности:");
        System.out.println("  1 — Лёгкий  (угадай число 1-20 за 7 попыток)");
        System.out.println("  2 — Средний (угадай число 1-50 за 5 попыток)");
        System.out.println("  3 — Сложный (угадай число 1-100 за 3 попытки)");

        while (true) {
            System.out.print("Твой выбор (1/2/3): ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= 3) {
                    difficulty = choice;
                    String[] names = {"", "Лёгкий", "Средний", "Сложный"};
                    System.out.println("Выбран уровень: " + names[difficulty]);
                    System.out.println();
                    return;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Введи 1, 2 или 3.");
        }
    }

    private void generateElements() {
        castleRow = 0;
        castleCol = random.nextInt(Board.SIZE);
        board.setCell(castleRow, castleCol, Board.CASTLE);

        hero = new Hero(Board.SIZE);
        board.setCell(hero.getY(), hero.getX(), Board.HERO);

        placeMonsters(NUM_SMALL_MONSTERS, true);
        placeMonsters(NUM_BIG_MONSTERS, false);
    }

    private void placeMonsters(int count, boolean isSmall) {
        int placed = 0;
        while (placed < count) {
            int col = random.nextInt(Board.SIZE);
            int row = random.nextInt(Board.SIZE);
            if (board.getCell(row, col).equals(Board.EMPTY)) {
                if (isSmall) {
                    SmallMonster sm = new SmallMonster(col, row);
                    smallMonsters.add(sm);
                    board.setCell(row, col, SmallMonster.SYMBOL);
                } else {
                    BigMonster bm = new BigMonster(col, row);
                    bigMonsters.add(bm);
                    board.setCell(row, col, BigMonster.SYMBOL);
                }
                placed++;
            }
        }
    }

    private void gameLoop() {
        System.out.println("Игра началась! Удачи!\n");

        while (true) {
            board.print(hero.getLives());
            printHeroPosition();

            int[] move = readMove();
            if (move == null) continue;

            int newCol = move[0];
            int newRow = move[1];

            if (!hero.isValidMove(newCol, newRow)) {
                System.out.println("Некорректный ход! Можно двигаться только на 1 клетку");
                System.out.println("по горизонтали или вертикали, не выходя за поле.");
                continue;
            }

            if (newCol == castleCol && newRow == castleRow) {
                moveHero(newCol, newRow);
                board.print(hero.getLives());
                System.out.println("*** ПОБЕДА! Ты добрался до замка! Поздравляю! ***");
                return;
            }

            SmallMonster sm = findSmallMonster(newCol, newRow);
            BigMonster   bm = findBigMonster(newCol, newRow);

            if (sm != null) {
                handleMonster(sm.giveTask(scanner), newCol, newRow, sm, null);
            } else if (bm != null) {
                handleMonster(bm.giveTask(difficulty, scanner), newCol, newRow, null, bm);
            } else {
                moveHero(newCol, newRow);
                System.out.println("Ход выполнен.");
            }

            if (hero.getLives() <= 0) {
                board.print(0);
                System.out.println("*** ПОРАЖЕНИЕ! Жизни закончились. Игра окончена. ***");
                return;
            }
        }
    }

    private void printHeroPosition() {
        int userX = hero.getX() + 1;
        int userY = Board.SIZE - hero.getY(); // row → Y (снизу вверх)
        System.out.println("Позиция героя: X=" + userX + ", Y=" + userY);
        System.out.println("Введи координаты следующего хода:");
    }

    private int[] readMove() {
        try {
            System.out.print("  X (1-5): ");
            int userX = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("  Y (1-5): ");
            int userY = Integer.parseInt(scanner.nextLine().trim());

            if (userX < 1 || userX > Board.SIZE || userY < 1 || userY > Board.SIZE) {
                System.out.println("X и Y должны быть от 1 до 5.");
                return null;
            }

            int col = userX - 1;
            int row = Board.SIZE - userY; // Y=5 → row=0, Y=1 → row=4
            return new int[]{col, row};
        } catch (NumberFormatException e) {
            System.out.println("Некорректный ввод — введи целые числа.");
            return null;
        }
    }

    private void handleMonster(boolean won, int newCol, int newRow,
                                SmallMonster sm, BigMonster bm) {
        if (won) {
            if (sm != null) smallMonsters.remove(sm);
            if (bm != null) bigMonsters.remove(bm);
            moveHero(newCol, newRow);
        } else {
            hero.takeDamage();
            System.out.println("Ты потерял жизнь! Осталось: " + hero.getLives());
        }
    }

    private void moveHero(int newCol, int newRow) {
        board.setCell(hero.getY(), hero.getX(), Board.EMPTY);
        hero.move(newCol, newRow);
        board.setCell(newRow, newCol, Board.HERO);
    }

    private SmallMonster findSmallMonster(int col, int row) {
        for (SmallMonster sm : smallMonsters) {
            if (sm.getX() == col && sm.getY() == row) return sm;
        }
        return null;
    }

    private BigMonster findBigMonster(int col, int row) {
        for (BigMonster bm : bigMonsters) {
            if (bm.getX() == col && bm.getY() == row) return bm;
        }
        return null;
    }
}
