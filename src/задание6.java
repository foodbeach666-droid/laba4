import java.util.Random;

public class задание6 {
    public static void main(String[] args) {
        Random rand = new Random();

        int rows = 4;
        int cols = 5;

        int[][] original = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                original[i][j] = rand.nextInt(100);
            }
        }

        int removeRow = rand.nextInt(rows);
        int removeCol = rand.nextInt(cols);

        System.out.println("Удаляем строку №" + removeRow + " и столбец №" + removeCol);

        System.out.println("Исходный массив:");
        printArray(original);

        int newRows = rows - 1;
        int newCols = cols - 1;
        int[][] newArray = new int[newRows][newCols];

        for (int i = 0; i < rows; i++) {
            if (i == removeRow) continue;

            for (int j = 0; j < cols; j++) {
                if (j == removeCol) continue;

                int newI = (i < removeRow) ? i : i - 1;
                int newJ = (j < removeCol) ? j : j - 1;
                newArray[newI][newJ] = original[i][j];
            }
        }

        System.out.println("Новый массив (без строки " + removeRow + " и столбца " + removeCol + "):");
        printArray(newArray);
    }

    private static void printArray(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.printf("%4d", arr[i][j]);
            }
            System.out.println();
        }
    }
}

