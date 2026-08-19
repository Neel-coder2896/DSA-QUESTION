import java.util.Scanner;

public class rotate_image {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [][] matrix={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };

        int [][] ans=new int[matrix.length][matrix.length];

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){

                ans[j][matrix.length-1-i]=matrix[i][j];

            }
        }

        System.out.println("the rotated matrix would be");

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){
                System.out.print(ans[i][j]);
            }
            System.out.println("  ");
        }
    }
    
}
