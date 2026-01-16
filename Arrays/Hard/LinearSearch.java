package Arrays.Hard;
import java .util.Scanner;
public class LinearSearch {
    public static int search(int key)
    {
        int[] arr={1,2,3,4,5,6,7,8,9,10,11};
        if(arr.length==0){
            return -1;
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==key){
                return i;
            }
            
        }
        return -1;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int key=sc.nextInt();
        if(search(key)==-1){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element found at index"+search(key));
        }

        
    
}}
