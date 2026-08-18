import java.util.Scanner;

public class missing_number_xor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size in the array");

        int size=sc.nextInt();

        int [] arr=new int[size];

        System.out.println("enter the element in the array");

        for(int i=0;i<size-1;i++){
            arr[i]=sc.nextInt();
        }

        int xor=0;

        for(int i=0;i<=size;i++){
            xor=xor^i;
        }

        for(int i=0;i<size-1;i++){
            xor=xor^arr[i];
        }

        System.out.println("the missing number in the array is " + xor);
    }
}
