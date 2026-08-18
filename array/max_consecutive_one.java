import java.util.Scanner;

public class max_consecutive_one {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int count=0;
        int maxi=0;

        for(int i=0;i<size;i++){
            if(arr[i]==1){
                count++;
                maxi=Math.max(count,maxi);
            }
            else{
                count=0;
            }
        }
        System.out.println("the max consecutive ine is " + maxi);
    }
}
