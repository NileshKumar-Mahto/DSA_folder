package ARRAYS;

public class Largest_Second_largest {
    public static void main(String[] args) {
        int arr[] = {1,2,6,3,5,78,34,123};
        int max = Integer.MIN_VALUE;
        int smin = Integer.MAX_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(max < arr[i]){
                smin = max;
                max = arr[i];
            }
            else{
                if(smin < max && smin < arr[i]){
                    smin = arr[i];
                }
            }
        }

        System.out.println("Largest element is "+max);
        System.out.println("second largest element is "+smin);
    }
}
