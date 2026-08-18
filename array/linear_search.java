import java.util.Scanner;

public class linear_search {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();

        int [] arr=new int[size];

        System.out.println("enter the element in the array");

        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the value of k to search for the element");
        int k=sc.nextInt();

        boolean found=false;

        for(int i=0;i<size;i++){
            if(arr[i]==k){
                System.out.println("the element is at " +i+ " index of the array");
                found=true;
                break;
            }

            
        }
        if(!found){
            System.out.println("element not found in the array");
        }

        

        
    }
    
}
