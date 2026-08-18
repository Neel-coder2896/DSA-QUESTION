import java.util.Scanner;

public class max_product_subarray_optimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int leftproduct=1;
        int rightproduct=1;
        int ans=arr[0];

        for(int i=0;i<size;i++){
            leftproduct=leftproduct==0?1:leftproduct;
            rightproduct=rightproduct==0?1:rightproduct;

            leftproduct=leftproduct*arr[i];

            rightproduct=rightproduct*arr[size-1-i];

            ans=Math.max(ans, Math.max(leftproduct, rightproduct));
        }

        System.out.println("the max product of thee subarray " + ans);
    }
}
