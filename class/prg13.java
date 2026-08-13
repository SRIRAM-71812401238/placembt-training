import java.util.*;
public class prg13 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7));
        int s_ind = 2;
        int e_ind = 5; 
        int c_ind = s_ind; 
        int temp = list.get(s_ind); 
        for (int itr = s_ind; itr < e_ind; itr++) {
            list.set(itr, list.get(itr + 1)); 
        }
        list.set(c_ind, temp); 
        c_ind++;
        System.out.println("List after shifting process: " + list);
    }
}
