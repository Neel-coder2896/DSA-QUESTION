import java.util.ArrayList;
import java.util.Scanner;

public class rearrange_by_sign {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int [] ans=new int[size];
        int positiveindex=0;
        int negativeindex=1;
        for(int i=0;i<size;i++){
            if(arr[i]<0){
                ans[negativeindex]=arr[i];
                negativeindex+=2;
            }
            else{
                ans[positiveindex]=arr[i];
                positiveindex+=2;
            }
        }

        System.out.println("the rearrange element would be");

        for(int i=0;i<size;i++){
            System.out.println(ans[i]);
        }

        
        

        

    }
}
