import java.util.Arrays;
import java.util.Scanner;

public class foursum_optimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the target to find the four sum");
        int target=sc.nextInt();
        Arrays.sort(arr);

        for(int i=0;i<size;i++){
            for(int j=i+1;j<size;j++){
                int k=j+1;
                int l=size-1;

                if(i>0 && arr[i]==arr[i-1]){
                    continue;
                }
                if(j>i+1 && arr[j]==arr[j-1]){
                    continue;

                }

                while(k<l){
                    int sum=arr[i]+arr[j]+arr[k]+arr[l];

                    if(sum<target){
                        k++;

                    }
                    else if(sum>target){
                        l--;
                    }
                    else{
                        System.out.println("qudarlet: " + arr[i] + " " + arr[j] + " " + arr[k] + " " + arr[l]);
                        k++;
                        l--;
                        while(k<l && arr[k]==arr[k-1]){
                            k++;
                        }
                        while(k<l && arr[l]==arr[l+1]){
                            l--;
                        }
                    }
                }
            }
        }
    }
}
