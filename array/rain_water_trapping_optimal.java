import java.util.Scanner;

public class rain_water_trapping_optimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int []arr=new int[size];
        System.out.println("enter the element in tne array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int left=0;
        int right=size-1;
        int ans=0;
        int leftmax=0;
        int rightmax=0;
        while(left<right){
            if(arr[left]<=arr[right]){
                if(arr[left]>leftmax){
                    leftmax=arr[left];
                }
                else{
                    ans+=leftmax-arr[left];
                }
                left++;
            }
            else{
                if(arr[right]>rightmax){
                    rightmax=arr[right];
                }
                else{
                    ans+=rightmax-arr[right];
                }
                right--;
            }
           
        }
        System.out.println("the water trapped "+ ans);
       
    }
}
