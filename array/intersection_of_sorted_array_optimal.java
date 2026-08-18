import java.util.ArrayList;
import java.util.Scanner;

public class intersection_of_sorted_array_optimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the first array");
        int size1=sc.nextInt();

        int[] arr1=new int[size1];

        System.out.println("enter the element in the first array");

        for(int i=0;i<size1;i++){
            arr1[i]=sc.nextInt();
        }

        System.out.println("enter the size of the second element");

        int size2=sc.nextInt();
        int [] arr2=new int[size2];

        System.out.println("enter the element in the second array");

        for(int i=0;i<size2;i++){
            arr2[i]=sc.nextInt();
        }

        int i=0;
        int j=0;
        ArrayList<Integer> intersection=new ArrayList<>();

        while(i<size1 && j<size2){
            if(arr1[i]<arr2[j]){
                i++;
            }
            else if(arr2[j]<arr1[i]){
                j++;
            }

            else{

                intersection.add(arr1[i]);
                i++;
                j++;

            }
        }

        System.out.println("intersection of the array "+intersection);
    }
}
