package Arrays.Medium;

public class SumofArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            
        }
        System.out.println(sum);
        //Sum of array with average
        double avg=(double)sum/arr.length;
        System.out.println(avg);
    }
    
}
