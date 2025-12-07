import java.util.Scanner;

public class findTheSmallestDivisorGivenAThreshold{
    public static void main(String[] args) {
        Scanner gh=new Scanner(System.in);
         System.out.print("Enter the size of the array: ");
        int n=gh.nextInt();
        System.out.print("Enter the values: ");
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
             nums[i]=gh.nextInt();
        }
        System.out.print("Enter the Threshold: ");
        int threshold=gh.nextInt();

        int result=smallestDivisor(nums, threshold);
        System.out.print("The smallest divisor is: "+result);
    }
    public static int smallestDivisor(int[] nums, int threshold) {
        int l=1;
        int h=nums[0];
        
        for(int arr2:nums){
            if(arr2>h){
                h=arr2;
            }
        }
        
        while(l<=h){
            int mid= (l+h)/2;
            int ans=valid(nums,mid);
            if(ans <=threshold){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return l;
    }
    private static int valid(int nums[] , int mid){
        
        int total=0;
        for(int i=0;i<nums.length;i++){
          total+=(nums[i]+mid-1)/mid;
        }
        return total;
    }
}
