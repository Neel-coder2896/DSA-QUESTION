import java.util.Scanner;

public class product_array_except_itself_mostoptimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int [] ans=new int[size];
        ans[0]=1;

        for(int i=1;i<size;i++){
            ans[i]=ans[i-1]*arr[i-1];
        }

        int suffix=1;

        for(int i=size-2;i>=0;i--){
            suffix*=arr[i+1];
            ans[i]*=suffix;
        }

        System.out.println("the answer would be");
        for(int i=0;i<size;i++){
            System.out.println(ans[i]);
        }
    }
}
