import java.util.Scanner;

public class move_zero_to_end_array {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the size of the element");

        int size=sc.nextInt();

        int[] arr=new int[size];

        System.out.println("enter the element in the array");

        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int j=0;

        for(int i=0;i<size;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;

                j++;

            }
        }

        System.out.println("zero at the end");

        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }

    }

    
}
