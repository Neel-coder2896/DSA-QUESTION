import java.util.Scanner;

public class removeduplicate {

    public static int Duplicate(int [] arr){

        int i=0;

        for(int j=0;j<arr.length;j++){
            if(arr[j]!=arr[i]){
                arr[i+1]=arr[j];
                i++;
            }
        }
        return i+1;

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter the size of the element");
        int size=sc.nextInt();

        int [] arr=new int[size];

        System.out.println("enter the element in the array");

        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int ans=Duplicate(arr);

        System.out.println("duplicate array " +ans);

        
    }
    
}
