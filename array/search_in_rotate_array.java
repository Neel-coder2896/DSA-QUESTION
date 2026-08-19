import java.util.Scanner;

public class search_in_rotate_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        } 

        System.out.println("enter the target to find the element in the array");
        int target=sc.nextInt();

        int start=0;
        int end=size-1;
        int index=-1;

        while(start<=end){
            int mid=start+(end-start)/2;
            if(arr[mid]==target){
                index=mid;
                break;
            }
            if(arr[start]<=arr[mid]){//left part sorted
                if(arr[start]<=target && target<=arr[mid]){//search in the left part
                    end=mid-1;

                }
                else{
                    start=mid+1;
                }

            }
            else{//right sorted
                if(arr[mid]<=target && target<=arr[end]){//search in th right part
                    start=mid+1;

                }
                else{
                    end=mid-1;
                }

            }
        }

        if(index==-1){
            System.out.println("the element is not found");
        }
        else{
            System.out.println("the index is found" + index);
        }
    }
}
