import java.util.ArrayList;
import java.util.Scanner;

public class rearrange_by_sign_unorder {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        ArrayList<Integer>positive=new ArrayList<>();
        ArrayList<Integer>negative=new ArrayList<>();

        for(int i=0;i<size;i++){
            if(arr[i]>0){
                positive.add(arr[i]);
            }
            else{
                negative.add(arr[i]);
            }
        }

        if(positive.size()>negative.size()){
            for(int i=0;i<negative.size();i++){
                arr[2*i]=positive.get(i);
                arr[2*i+1]=negative.get(i);

            }

            int index=negative.size()*2;
            for(int i=negative.size();i<positive.size();i++){
                arr[index]=positive.get(i);
                index++;
            }
        }
        else{
             for(int i=0;i<positive.size();i++){
                arr[2*i]=positive.get(i);
                arr[2*i+1]=negative.get(i);

            }

            int index=positive.size()*2;
            for(int i=positive.size();i<negative.size();i++){
                arr[index]=negative.get(i);
                index++;
            }

        }
        System.out.println("the array would be");
        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }
    }
    
}
