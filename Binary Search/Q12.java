class Q12{
    public int minEatingSpeed(int[] piles,int h){
        int max = piles[0];
        for(int i : piles){
            max = Math.max(max,i);
        }
        int left = 1;
        int right = max;
        while(left<=right){
            int mid = left + (right - left) / 2;
            if(speed(piles, h, mid)){
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
    public boolean speed(int[] piles,int h,int k){
        int hours = 0;
        for(int pile:piles){
            hours = hours + (pile+k-1) / k ;
        }
        return hours <= h;
    }
    public static void main(String[] args) {
        int[] piles = {3,6,7,11};
        int h = 8;
        Q12 obj = new Q12();
        System.out.println(obj.minEatingSpeed(piles,h));
    }
}