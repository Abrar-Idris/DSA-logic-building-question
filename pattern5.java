import java.util.Scanner;

public class pattern5 {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Lenegth of square");
        int n = sc.nextInt();

        char ch= 'A';
        for(int row = 0;row<n;row++){ 
          for(int column = 0; column<n;column++){
           System.out.print((char)(ch)+" ");
           ch++;
            
          }
          System.out.println();
          }

}
    
}
