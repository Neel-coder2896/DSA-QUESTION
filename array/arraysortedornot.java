import java.util.Scanner;

public class arraysortedornot {

    public static boolean isSorted(int [] arr){

        for(int i=1;i<arr.length;i++){
            if(arr[i]>=arr[i-1]){

            }
            else{
                return false;
            }
        }

        return true;



    }
    public static void  main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the element");
        int size=sc.nextInt();

        int[] arr=new int[size];
        System.out.println("enter the element in the array");



        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        boolean ans=isSorted(arr);

        System.out.println("array is sorted "+ ans);



        
    }
}
