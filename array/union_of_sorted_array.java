import java.util.HashSet;
import java.util.Scanner;

public class union_of_sorted_array {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the first array");
        int size1=sc.nextInt();

        int [] arr1=new int[size1];

        System.out.println("enter the element of the first array");

        for(int i=0;i<size1;i++){
            arr1[i]=sc.nextInt();
        }

        System.out.println("enter the size of the second array");
        int size2=sc.nextInt();

        int [] arr2=new int[size2];

        System.out.println("enter the element of the second array");

        for(int i=0;i<size2;i++){
            arr2[i]=sc.nextInt();
        }

        for(int i=0;i<size1;i++){
            set.add(arr1[i]);
        }

        for(int i=0;i<size2;i++){
            set.add(arr2[i]);
        }

        int [] union=new int[set.size()];


        int j=0;

        for(int it:set){
            union[j++]=it;
        }

        System.out.println("the union of two sorted array");

        for(int i=0;i<union.length;i++){
            System.out.println(union[i]+" ");
        }

        
    }
    
}
