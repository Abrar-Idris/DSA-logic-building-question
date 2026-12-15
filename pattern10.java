import java.util.Scanner;

public class pattern10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Lenegth of square");
        int n = sc.nextInt();
       
    int num = 1;
    for(int i =0; i<n;i++){
        for(int j=1; j<=i+1; j++){
            System.out.print(num+ " ");
            num++;
        }
        
        System.out.println();
    }
    }
    
}
