import java.util.Scanner;
public class задание8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для шифрования:");
        String text = scanner.nextLine();

        System.out.println("Введите ключ (целое число):");
        int key = scanner.nextInt();
        scanner.nextLine();

        String encrypted = encrypt(text, key);
        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        String response = "";
        while (true) {
            response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("y") || response.equals("n")) {
                break;
            }
            System.out.println("Введите корректный ответ (y/n):");
        }

        if (response.equals("y")) {
            String decrypted = encrypt(encrypted, -key);
            System.out.println("Исходный текст: " + decrypted);
        } else {
            System.out.println("До свидания!");
        }

        scanner.close();
    }

    private static String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';

                int offset = (c - base + key) % 26;
                if (offset < 0) {
                    offset += 26;
                }
                char shifted = (char) (base + offset);
                result.append(shifted);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}



