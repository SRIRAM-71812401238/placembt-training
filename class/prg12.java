import java.util.ArrayList;
import java.util.Scanner;
public class prg12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter the elements: ");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        int swapCount = 0;
        boolean stopSorting = false;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j) > list.get(j + 1)) {
                    int temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);        
                    swapCount++;
                    if (swapCount == 4) {
                        stopSorting = true;
                        break; 
                    }
                }
            }
            if (stopSorting) {
                break; 
            }
        }
        System.out.println("List after sorting process: " + list);
        System.out.println("Total swaps performed: " + swapCount);
    }
}
