import java.util.Scanner;

public class secondlargest {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("enter the size of the element");
        int size=sc.nextInt();

        int [] arr=new int[size];

        System.out.println("enter the element of the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int largest=0;
        int secondlarge=-1;

        for(int i=0;i<size;i++){
            if(arr[i]>largest){
                secondlarge=largest;
                largest=arr[i];
            }

            else if(arr[i]<largest && arr[i]>secondlarge){
                secondlarge=arr[i];

            }
        }
        System.out.println("largest element in the array is "+ largest);
        System.out.println("second largest element in the array is "+ secondlarge);
    }
}
