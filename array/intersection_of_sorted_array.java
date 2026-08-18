import java.util.ArrayList;
import java.util.Scanner;

public class intersection_of_sorted_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the first array");
        int size1=sc.nextInt();

        int [] arr1=new int[size1];

        System.out.println("enter the element in the first array");
        for(int i=0;i<size1;i++){
            arr1[i]=sc.nextInt();
        }

        System.out.println("enter the size of the second array");
        int size2=sc.nextInt();

        int [] arr2=new int[size2];

        System.out.println("enter the element in the second array");

        for(int i=0;i<size2;i++){
            arr2[i]=sc.nextInt();
        }


        int [] visited=new int[size2];
        ArrayList<Integer> ans=new ArrayList<>();


        for(int i=0;i<size1;i++){
            for(int j=0;j<size2;j++){
                if(arr1[i]==arr2[j] && visited[j]==0){

                    ans.add(arr1[i]);
                    visited[j]=1;
                    break;

                }

                if(arr2[j]>arr1[i]){
                    break;
                }
            }
        }

        System.out.println("the intersection of the two array");

        for(int i=0;i<ans.size();i++){
            System.out.println(ans.get(i)+" ");

        }
    }
    
}
