import java.util.Scanner;

public class ArithmeticExpression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expression = sc.nextLine().trim().replaceAll("\\s+", "");

        int operatorIndex = -1;
        char operator = '\0';

        // Start at index 1 so a leading minus sign is treated as part of the number.
        for (int i = 1; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                operatorIndex = i;
                operator = ch;
                break;
            }
        }

        if (operatorIndex == -1) {
            System.out.println("Invalid expression");
            return;
        }

        try {
            double first = Double.parseDouble(expression.substring(0, operatorIndex));
            double second = Double.parseDouble(expression.substring(operatorIndex + 1));
            double result;

            switch (operator) {
                case '+': result = first + second; break;
                case '-': result = first - second; break;
                case '*': result = first * second; break;
                case '/':
                    if (second == 0) {
                        System.out.println("Cannot divide by zero");
                        return;
                    }
                    result = first / second;
                    break;
                default:
                    System.out.println("Invalid operator");
                    return;
            }

            if (result == (long) result) {
                System.out.println((long) result);
            } else {
                System.out.println(result);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid expression");
        }
    }
}
