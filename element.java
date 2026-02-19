package assessment;
import java.util.*;

class element {
    public static void main(String[] args) {
        int array[] = {10, 20, 30, 40, 50};
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   
        
       
        if (n >= 0 && n < array.length) {
            System.out.println("Nth element = " + array[n-1]);
        } else {
            System.out.println("Invalid index");
        }
        sc.close();
    }
}