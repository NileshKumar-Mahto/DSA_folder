package ARRAYS;

public class binary_search {
    public static void main(String[] args) {
        int arr[] = {1,2,4,6,8,9,24};
        int key = 5;
        int s = 0 , e = arr.length-1;
        while (s<=e) {
            int mid = s+e;
            if(arr[mid] == key){
                System.out.println(""+key+" available at index "+mid);
                return;
            }
            else if(arr[mid] < key){
                s = mid+1;
            }
            else{
                e = mid-1;
            }
        }
        if(e < 0 || s > e){
            System.out.println("key is not available");
        }
    }
}
