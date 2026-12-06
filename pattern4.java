import java.util.Scanner;

public class pattern4 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Lenegth of square");
        int n = sc.nextInt();

        int num= 1;
        for(int row = 0;row<n;row++){ 
          for(int column = 0; column<n;column++){
           System.out.print(num+" ");
           num++;
            
          }
          System.out.println();
          }

        }
        

    }
    
