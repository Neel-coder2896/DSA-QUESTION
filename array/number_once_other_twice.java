import java.util.Scanner;

public class number_once_other_twice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        

        for(int i=0;i<size;i++){
            int count=0;

           int num=arr[i];
           for(int j=0;j<size;j++){
            if(arr[j]==num){
                count++;
            }
           }

           if(count==1){
            System.out.println("the single element is " + num);
        }
        }

        
    }
}
