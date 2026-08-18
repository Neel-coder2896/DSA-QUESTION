import java.util.Scanner;

public class rotatearray_left_byone {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the element");
        int size=sc.nextInt();

        int [] arr=new int[size];

        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int temp=arr[0];

        for(int i=1;i<size;i++){
            arr[i-1]=arr[i];
        }

        arr[size-1]=temp;

    System.out.println("array after the rotation");

    for(int i=0;i<size;i++){
        System.out.println(arr[i]);

    }
}
    
}
