import java.util.Scanner;

public class pattern13 {
 public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Lenegth of square");
        int n = sc.nextInt();
         
        int num = 1;
    for(int i =1; i<=n; i++){
        for(int j =0; j<n-i; j++){
            System.out.print("  ");

        }
        for(int j = 0; j<i;j++){
            System.out.print(num+" ");
        }

        for(int j = 1; j<i;j++){
            System.out.print(num+" ");
        }
        num++;
        
        System.out.println();
    }
       
    }
}
   
