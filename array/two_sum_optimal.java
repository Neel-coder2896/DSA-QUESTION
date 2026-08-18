import java.util.Arrays;
import java.util.Scanner;

public class two_sum_optimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the target");
        int target=sc.nextInt();

        Arrays.sort(arr);

        int left=0;
        int right=size-1;
        while(left<right){
            int sum=arr[left]+arr[right];

            if(sum==target){
                System.out.println("element are " + arr[left] + "and" + arr[right]);

                return;
            }

            else if(sum<target){
                left++;
            }
            else{
                right--;
            }

        }
        System.out.println("no pair found");
    }
}
