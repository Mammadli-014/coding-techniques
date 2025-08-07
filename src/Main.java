public class Main {
    public static void main(String[] args) {
        SlidingWindow s=new SlidingWindow();
        s.maxSubArrStable(new int[]{1,2,4,10,6,20,30,-10,7,9},3);
        s.longestSubarrayWithinSum(new int[]{1,2,4,10,6,20,30,-10,7,9},20);
    }
}