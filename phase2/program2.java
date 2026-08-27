import java.util.*;
public class program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter expression: ");
        String exp = sc.nextLine();        
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < exp.length(); i++) {
            stack.push(exp.charAt(i));
        }
        StringBuilder invertedExp = new StringBuilder();
        while (!stack.isEmpty()) {
            char ch = stack.pop();
            if (ch == '(') {
                invertedExp.append(')');
            } else if (ch == ')') {
                invertedExp.append('(');
            } else {
                invertedExp.append(ch);
            }
        }
        System.out.println("Result using Stack: " + invertedExp.toString());
    }
}
