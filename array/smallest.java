import java.util.Scanner;

public class smallest {

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the array");

        int size=sc.nextInt();

        int[] arr=new int[size];

        System.out.println("enter the element");

        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();

        }

        int smallest=arr[0];

        for(int i=0;i<size;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }

        System.out.println("largest element in the array is " +smallest);



    }
    
}
