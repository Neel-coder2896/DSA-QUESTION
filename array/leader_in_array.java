import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class leader_in_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int max=Integer.MIN_VALUE;
        ArrayList<Integer> ans=new ArrayList<>();

        for(int i=size-1;i>=0;i--){
            if(arr[i]>max){
                ans.add(arr[i]);
            }
            max=Math.max(max, arr[i]);
        }
        Collections.reverse(ans);

        System.out.println("the leader in the array are " + ans);

    }
}
