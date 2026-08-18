import java.util.ArrayList;
import java.util.Scanner;

public class union_of_sorted_array_optimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the first array");
        int size1=sc.nextInt();

        int [] arr1=new int[size1];
        System.out.println("enter the element in the fisrt array");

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

        int i=0;
        int j=0;

        ArrayList<Integer> list=new ArrayList<>();

        while(i<size1 && j<size2){
            if(arr1[i]<arr2[j]){
                if(list.size()==0 || list.get(list.size()-1)!=arr1[i]){
                    list.add(arr1[i]);
                }
                i++;


            }
            else if(arr2[j]<arr1[i]){

                if(list.size()==0 || list.get(list.size()-1)!=arr2[i]){
                    list.add(arr2[i]);
                }
                j++;

            }

            else{

                if (list.size() == 0 || list.get(list.size() - 1) != arr1[i]) {
                    list.add(arr1[i]);
                }

                i++;
                j++;

            }

          
        }

         // Remaining elements of arr1
        while (i < size1) {

            if (list.size() == 0 || list.get(list.size() - 1) != arr1[i]) {
                list.add(arr1[i]);
            }

            i++;
        }

        // Remaining elements of arr2
        while (j < size2) {

            if (list.size() == 0 || list.get(list.size() - 1) != arr2[j]) {
                list.add(arr2[j]);
            }

            j++;
        }

        System.out.println("List: " + list);


    }
    
}
