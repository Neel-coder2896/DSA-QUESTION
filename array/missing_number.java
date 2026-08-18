import java.util.Scanner;

public class missing_number {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the array");
        int size=sc.nextInt();

        System.out.println("enter the element in the array");
        int [] arr=new int[size];

        for(int i=0;i<size-1;i++){
            arr[i]=sc.nextInt();
        }

        

        int sum=0;
        int totalsum;
        int n=size;

        for(int i=0;i<size-1;i++){
            sum+=arr[i];
        }

        totalsum=n*(n+1)/2;

        int ans=totalsum-sum;
 
        System.out.println("the missing number is " +ans);

        







    }

    
}
