public class задание7 {
    public static void main(String[] args) {
        final int SIZE = 9;

        int[][] array = new int[SIZE][SIZE];
        int value = 1;

        for (int i = 0; i < SIZE; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < SIZE; j++) {
                    array[i][j] = value++;
                }
            } else {
                for (int j = SIZE - 1; j >= 0; j--) {
                    array[i][j] = value++;
                }
            }
        }
        System.out.println("Массив 9×9, заполненный «змейкой»:");
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.printf("%4d", array[i][j]);
            }
            System.out.println();
        }
    }
}

