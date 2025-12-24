import java.util.Random;
public class задание5 {
    public static void main(String[] args) {
        Random rand = new Random();
        int rows = 3;
        int cols = 5;

        int[][] original = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                original[i][j] = rand.nextInt(100);
            }
        }

        System.out.println("Исходный массив:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(original[i][j]);
            }
            System.out.println();
        }
        int[][] transposed = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = original[i][j];
            }
        }

        System.out.println("Транспонированный массив:");
        for (int i = 0; i < cols; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(transposed[i][j]);
            }
            System.out.println();
        }
    }
}

