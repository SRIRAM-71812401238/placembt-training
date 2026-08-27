import java.util.Stack;

public class prg23 {
    public static void main(String[] args) {

        String[] arr = {"this", "is", "java", "placement", "class"};
        Stack<String> stack = new Stack<>();
        for (String word : arr) {
            stack.push(word);
        }
        String[] answer = new String[arr.length];
        int index = 0;
        int s=answer.length;
        while (!stack.isEmpty()) {
            answer[index] = stack.pop();
            index++;
        }    
        System.out.print("Reversed sentence: ");
        for (int i = 0; i < s; i++) {
            System.out.print(answer[i]);
            if (i < s - 1) {
                System.out.print(" ");
            }
            
        }
    }
}
