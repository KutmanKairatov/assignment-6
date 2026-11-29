import java.util.Scanner;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();

        char answer = '\0';
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (text.indexOf(ch) == text.lastIndexOf(ch)) {
                answer = ch;
                break;
            }
        }

        if (answer == '\0') {
            System.out.println("No non-repeating character");
        } else {
            System.out.println(answer);
        }
    }
}
