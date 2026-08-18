import java.util.Scanner;

public class rain_water_trapping {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int[] left=new int[size];
        int[] right=new int[size];

        left[0]=arr[0];
        for(int i=1;i<size;i++){
            left[i]=Math.max(left[i-1],arr[i]);

        }
        right[size-1]=arr[size-1];
        for(int i=size-2;i>=0;i--){
            right[i]=Math.max(right[i+1],arr[i]);

        }
        int ans=0;
        for(int i=0;i<size;i++){
            ans+=Math.min(left[i],right[i])-arr[i];
        }
        System.out.println("the water stored will be " + ans);
    }
}
