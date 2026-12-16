import java.util.Scanner;

public class pattern15 {
        public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Lenegth of square");
        int n = sc.nextInt();
         
    //upper half
    for(int i =0; i<n; i++){
            //space 
        for(int j =0; j<n-i-1; j++){
            System.out.print(" ");

        }
          System.out.print("*");

          if(i!= 0){
             for(int j =0; j<2*i-1; j++){
            System.out.print(" ");

        }
        System.out.print("*");
          }
       
        System.out.println();
    }


        // Lower half
        for (int i =n - 1; i>= 1; i--) {

            for (int j =1; j<=n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2 * i - 1; j++) {

                if (j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
       
    }
}



