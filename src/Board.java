// board[row][col], row=0 — верхняя строка (замок), row=4 — нижняя (герой)
public class Board {

    public static final int SIZE = 5;

    public static final String EMPTY  = "__";
    public static final String CASTLE = "З ";
    public static final String HERO   = "Гг";

    private final String[][] grid;

    public Board() {
        grid = new String[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = EMPTY;
            }
        }
    }

    public String getCell(int row, int col)             { return grid[row][col]; }
    public void   setCell(int row, int col, String val) { grid[row][col] = val;  }

    public void print(int lives) {
        System.out.println();
        String border = "+----+----+----+----+----+";

        System.out.println("     X=1  X=2  X=3  X=4  X=5");
        System.out.println(border);

        for (int row = 0; row < SIZE; row++) {
            int yLabel = SIZE - row; // Y=5 вверху, Y=1 внизу
            System.out.printf("Y=%d ", yLabel);
            for (int col = 0; col < SIZE; col++) {
                System.out.print("| " + grid[row][col] + " ");
            }
            System.out.println("|");
            System.out.println(border);
        }

        StringBuilder hearts = new StringBuilder();
        for (int i = 0; i < lives; i++)  hearts.append("<3 ");
        for (int i = lives; i < 3; i++)  hearts.append("-- ");
        System.out.println("Жизни: " + hearts.toString().trim() + "  (" + lives + "/3)");
        System.out.println();
    }
}
