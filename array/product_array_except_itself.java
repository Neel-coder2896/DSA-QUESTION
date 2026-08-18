import java.util.Scanner;

public class product_array_except_itself {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int [] ans=new int[size];

        for(int i=0;i<size;i++){
            int product=1;
            for(int j=0;j<size;j++){
                if(i!=j){
                    product=product*arr[j];

                }
                

            }
            ans[i]=product;
        }
        System.out.println("the answer would be");
        for(int i=0;i<size;i++){
            System.out.println(ans[i]);
        }
    }
}
