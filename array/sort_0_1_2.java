import java.util.Scanner;

public class sort_0_1_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int count0=0;
        int count1=0;
        int count2=0;

        for(int i=0;i<size;i++){
            if(arr[i]==0){
                count0++;
            }
            else if(arr[i]==1){
                count1++;

            }
            else{
                count2++;
            }
        }

        for(int i=0;i<count0;i++){
            arr[i]=0;
        }
        for(int i=count0;i<count0+count1;i++){
            arr[i]=1;
        }
        for(int i=count0+count1;i<size;i++){
            arr[i]=2;
        }


        System.out.println("the sorted array is");

        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
            
        }


    }
}
