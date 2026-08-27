import java.util.*;
public class prg22 {
    void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(10);
        stack.push(1);
        stack.push(20);
        stack.push(1);
        stack.push(30);
        stack.push(5);
        stack.push(2);
        stack.push(3);
        stackOperations(stack);
    }
    public int stackOperations(Stack<Integer> stack){
        System.out.println("Operations : \n 1. Push \n 2. Pop \n 3. Peek \n 4. Display \n 5. Exit");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter the element to push : ");
                int element = sc.nextInt();
                stack.push(element);
                break;
            case 2:
                if(stack.isEmpty()){
                    System.out.println("Stack is empty");
                } else {
                    System.out.println("Popped element : " + stack.pop());
                }
                break;
            case 3:
                if(stack.isEmpty()){
                    System.out.println("Stack is empty");
                } else {
                    System.out.println("Top element : " + stack.peek());
                }
                break;
            case 4:
                if(stack.isEmpty()){
                    System.out.println("Stack is empty");
                } else {
                    System.out.println("Stack elements : " + stack);
                }
                break;
            case 5:
                System.exit(0);
            default:
                System.out.println("Invalid choice");
        }
        return 0;   
    }
}