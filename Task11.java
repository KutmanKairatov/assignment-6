import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] words = sc.nextLine().toLowerCase().trim().split("\\s+");
        String result = "";

        for (String word : words) {
            if (word.isEmpty()) continue;
            result += Character.toUpperCase(word.charAt(0))
                    + word.substring(1) + " ";
        }
        System.out.println(result.trim());
    }
}
