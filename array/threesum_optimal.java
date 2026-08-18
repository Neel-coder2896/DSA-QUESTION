import java.util.Arrays;
import java.util.Scanner;

public class threesum_optimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        Arrays.sort(arr);

        
        for(int i=0;i<size;i++){
            int j=i+1;
            int k=size-1;

            if (i > 0 && arr[i] == arr[i - 1]) {
                 continue;
            }

            while(j<k){
                int sum=arr[i]+arr[j]+arr[k];

                if(sum<0){
                    j++;
                }
                else if(sum>0){
                    k--;
                }
                else{

                    System.out.println(
                             "Triplet: " + arr[i] + " " + arr[j] + " " + arr[k]
                        );
                    j++;
                        k--;
                    while(j<k && arr[j]==arr[j-1]){
                        j++;
                    }
                    while(j<k && arr[k]==arr[k+1]){
                        k--;
                    }
                }

            }

           


        }
    }
}
