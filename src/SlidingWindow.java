public class SlidingWindow {
    public void maxSubArrStable(int [] arr,int num){
        int curr=0;
        for (int i =0; i<num; i++)
            curr+=arr[i];
        int max=curr;
        for (int i = num; i <arr.length; i++) {
            curr = curr +arr[i] -arr[i-num];
            max=(curr>max)?curr:max;
        }
        System.out.println("The maximum sum subarray is:"+max);
    }

    public void longestSubarrayWithinSum(int [] arr,int maxSum){
    int firstPointer=-1,curr=0,best=0;
        for (int i = 0; i < arr.length; i++) {
            curr+=arr[i];
            while (curr > maxSum){
                firstPointer++;
                curr-=firstPointer;
            }
            best=(best>(i-firstPointer))?best:(i-firstPointer);
        }

        System.out.println(best);
    }

}
