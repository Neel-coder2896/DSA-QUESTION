import java.util.Scanner;

public class rotate_image_optimal {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int [][] matrix={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };

        //tranpose of the matrix

        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix.length;j++){
                //matrix[j][i]=matrix[i][j];

                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
            //reverse the every row of the matrix

            int left=0;
            int right=matrix[i].length-1;

            while(left<right){
                int temp=matrix[i][left];
                matrix[i][left]=matrix[i][right];
                matrix[i][right]=temp;

                left++;
                right--;
            }
        }

        System.out.println("the transpose matrix is ");

        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println("  ");
        }
    }
}
