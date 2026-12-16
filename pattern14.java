import java.util.Scanner;

public class pattern14 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Lenegth of square");
        int n = sc.nextInt();
         
    
    for(int i =1; i<=n; i++){
        for(int j =0; j<n-i; j++){
            System.out.print("  ");

        }
          int num1 = 1;
        for(int j = 0; j<i;j++){
            System.out.print(num1+" ");
            num1++;

        }
          int num2 = i-1;
        for(int j = 1; j<i;j++){
            System.out.print(num2+" ");
            num2--;

        }
       
        
        System.out.println();
    }
       
    }
}
