import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine().toLowerCase();
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if ("aeiou".indexOf(text.charAt(i)) != -1) {
                count++;
            }
        }
        System.out.println("Vowels = " + count);
    }
}
