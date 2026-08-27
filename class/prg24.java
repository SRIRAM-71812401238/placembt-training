import java.util.Stack;

public class prg24 {
    public static void main(String[] args) {
        String[] arr = {"this", "is", "java", "placement", "class"};
        int n = arr.length;
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            String word = arr[i];           
            for (int j = 0; j < word.length(); j++) {
                stack.push(word.charAt(j));
            }
            if (i < n - 1) {
                stack.push(' ');
            }
        }
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
        System.out.println();
    }
}
