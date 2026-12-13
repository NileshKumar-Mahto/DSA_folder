package ARRAYS;

public class Max_SubArray_Elements {
    public static void main(String[] args) {
        int arr[] = {1,-2, 6,-1,3};

        int max_SubArraySum = Integer.MIN_VALUE;


        //worst case time complexity O(n3)
        // for(int i = 0; i < arr.length; i++){
        //     for(int j = i; j < arr.length; j++){
        //         int sum = 0;
        //         for(int k = i; k <= j; k++){
        //             // System.out.print(" "+arr[k]);
        //              sum += arr[k];
        //         }
        //         max_SubArraySum = Math.max(max_SubArraySum, sum);
        //     }
        // }
        // System.out.println(max_SubArraySum);

        //time complexity O(n)
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
            max_SubArraySum = Math.max(max_SubArraySum, sum);
            if(sum < 0){
                sum = 0;
            }
        }
        System.out.println(max_SubArraySum);
    }
}
