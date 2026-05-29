import java.util.Random;

public class Hero {

    private int x, y;
    private int lives = 3;
    private final int sizeBoard;

    public Hero(int sizeBoard) {
        this.sizeBoard = sizeBoard;
        Random r = new Random();
        this.y = sizeBoard - 1; // нижняя строка
        this.x = r.nextInt(sizeBoard);
    }

    public int getX()     { return x; }
    public int getY()     { return y; }
    public int getLives() { return lives; }

    public void takeDamage() {
        lives--;
    }

    public boolean isValidMove(int newX, int newY) {
        if (newX < 0 || newX >= sizeBoard || newY < 0 || newY >= sizeBoard) {
            return false;
        }
        int dx = Math.abs(newX - x);
        int dy = Math.abs(newY - y);
        return (dx == 1 && dy == 0) || (dx == 0 && dy == 1);
    }

    public void move(int newX, int newY) {
        this.x = newX;
        this.y = newY;
    }
}
