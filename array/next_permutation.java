import java.util.Scanner;

public class next_permutation {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the element");
        int size=sc.nextInt();
        int [] arr=new int[size];
        System.out.println("enter the element in the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }

        int index=-1;
        for(int i=size-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                index=i;
                break;
            }
        }

        if(index==-1){
            int left=0;
            int right=size-1;

            while(left<right){
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;

                left++;
                right--;
            }

        }
        else{

            for(int i=size-1;i>index;i--){
            if(arr[i]>arr[index]){
                int temp=arr[i];
                arr[i]=arr[index];
                arr[index]=temp;

                break;
            }
        }

        }

        

        int reverseleft=index+1;
        int reverseright=size-1;

        while(reverseleft<reverseright){
            int temp=arr[reverseleft];
            arr[reverseleft]=arr[reverseright];
            arr[reverseright]=temp;

            reverseleft++;
            reverseright--;
        }

        System.out.println("the answer of the permutation is");

        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }
    }
}


//leetcode problem 

// class Solution {
//     public void nextPermutation(int[] nums) {

//         int n = nums.length;

//         // Step 1: Find breakpoint
//         int index = -1;

//         for (int i = n - 2; i >= 0; i--) {
//             if (nums[i] < nums[i + 1]) {
//                 index = i;
//                 break;
//             }
//         }

//         // No breakpoint -> array is in descending order
//         if (index == -1) {

//             int left = 0;
//             int right = n - 1;

//             while (left < right) {
//                 int temp = nums[left];
//                 nums[left] = nums[right];
//                 nums[right] = temp;

//                 left++;
//                 right--;
//             }

//         } else {

//             // Step 2: Find next greater element
//             for (int i = n - 1; i > index; i--) {

//                 if (nums[i] > nums[index]) {

//                     int temp = nums[i];
//                     nums[i] = nums[index];
//                     nums[index] = temp;

//                     break;
//                 }
//             }

//             // Step 3: Reverse suffix
//             int reverseleft = index + 1;
//             int reverseright = n - 1;

//             while (reverseleft < reverseright) {

//                 int temp = nums[reverseleft];
//                 nums[reverseleft] = nums[reverseright];
//                 nums[reverseright] = temp;

//                 reverseleft++;
//                 reverseright--;
//             }
//         }
//     }
// }