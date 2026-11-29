import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expression = sc.nextLine().replaceAll("\\s+", "");
        int pos = -1;

        for (int i = 1; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Invalid expression");
            return;
        }

        double a = Double.parseDouble(expression.substring(0, pos));
        double b = Double.parseDouble(expression.substring(pos + 1));
        char op = expression.charAt(pos);
        double answer = 0;

        if (op == '+') answer = a + b;
        else if (op == '-') answer = a - b;
        else if (op == '*') answer = a * b;
        else if (op == '/') {
            if (b == 0) {
                System.out.println("Cannot divide by zero");
                return;
            }
            answer = a / b;
        }

        if (answer == (long) answer) {
            System.out.println((long) answer);
        } else {
            System.out.println(answer);
        }
    }
}
