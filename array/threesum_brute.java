import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class threesum_brute {
    public static void main(String [] args){

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        HashSet<List<Integer>>st=new HashSet<>();

        for(int i=0;i<size;i++){
            for(int j=i+1;j<size;j++){
                for(int k=j+1;k<size;k++){
                    if(arr[i]+arr[j]+arr[k]==0){
                         List<Integer> ans = Arrays.asList(
                                arr[i],
                                arr[j],
                                arr[k]
                        );

                        Collections.sort(ans);

                        st.add(ans);

                        // System.out.println("the elements are " + arr[i] + " " + arr[j] + " " + arr[k]);                    }
                }
            }
        }

        

    }
    System.out.println("Unique triplets are:");

        for (List<Integer> triplet : st) {
            System.out.println(triplet);
        }

}

}



