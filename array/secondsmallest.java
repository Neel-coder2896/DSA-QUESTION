import java.util.Scanner;

public class secondsmallest {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("enter the size of the element");
        int size=sc.nextInt();

        int [] arr=new int[size];

        System.out.println("enter the element of the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int smallest=arr[0];
        int secondsmall=Integer.MAX_VALUE;

        for(int i=0;i<size;i++){
            if(arr[i]<smallest){
                secondsmall=smallest;
                smallest=arr[i];
            }

            else if(arr[i]!=smallest && arr[i]<secondsmall){
                secondsmall=arr[i];

            }
        }
        System.out.println("smallest element in the array is "+ smallest);
        System.out.println("second smallest element in the array is "+ secondsmall);
    }
}
