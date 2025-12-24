public class задание3 {
    public static void main(String[] args) {

        int height = 4;
        int width = 6;

        int[][] arr = new int[height][width];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                arr[i][j] = 2;
                 System.out.print(arr[i][j]);
             }
            System.out.println();
        }
    }
}
