import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine().trim();

        int count = text.isEmpty() ? 0 : text.split("\\s+").length;
        System.out.println("Words = " + count);
    }
}
