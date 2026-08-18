import java.util.Scanner;

public class max_product_subarray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int maxproduct=Integer.MIN_VALUE;

        for(int i=0;i<size;i++){
            int product=1;

            for(int j=i;j<size;j++){
                product=product*arr[j];

                maxproduct=Math.max(maxproduct, product);
            }
        }

        System.out.println("the max product of the subarray is " + maxproduct);

    }
}
