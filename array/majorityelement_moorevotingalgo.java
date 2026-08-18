import java.util.Scanner;

public class majorityelement_moorevotingalgo {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int count=0;
        int element=0;
//first loop will find the majority canditate in the array
        for(int i=0;i<size;i++){
            if(count==0){
                count=1;
                element=arr[i];
            }
            else if(arr[i]==element){
                count++;

            }
            else{
                count--;
            }
        }
        //second will be used that wether the majority element exists in the array or not
        int count1=0;
        for(int i=0;i<size;i++){
            if(arr[i]==element){
                count1++;
            }
        }

        if(count1>size/2){
            System.out.println("the majority element is " + element);
        }
    }
}
