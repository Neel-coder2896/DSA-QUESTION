import java.util.*;

public class rotatearray_left_bykplace {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the element");
        int size=sc.nextInt();

        int [] arr=new int[size];

        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("enter the value of k to rotate it left");
        int k=sc.nextInt();

        k=k%size;

      //add the element into the list of the k it will add the first k element  

        for(int i=0;i<k;i++){
            list.add(arr[i]);
        }
        //it will move the number which is not in the list
        for(int i=k;i<size;i++){
            arr[i-k]=arr[i];

        }
        //we will add the number which is present in to the list
        for(int i=size-k;i<size;i++){
            arr[i]=list.get(i-(size-k));
        }


        System.out.println("after rotation array will be");

        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }

        


    }
}
