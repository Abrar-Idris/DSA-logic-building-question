import java.util.HashSet;

public class containsDuplicate {
   public static void main(String[] args) {
    
    int[] arr= {1,2,3,4,1};
    HashSet<Integer> set = new HashSet<>();

    for(int i=0;i<arr.length;i++){
        if(!set.add(arr[i])){
            System.out.println(true);
            return;
        }
    }

System.out.println(false);
   } 
}
