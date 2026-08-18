import java.util.Scanner;

public class number_once_other_twice_xor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int xor=0;
        for(int i=0;i<size;i++){
            xor=xor^arr[i];
        }
        System.out.println("the single element is " + xor);
    }
}
