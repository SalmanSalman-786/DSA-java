public class Q13 {
    public int shipWithinDays(int[] weights,int days){
        int low = 0;
        int max = 0;
        for(int weight:weights){

            low = Math.max(low,weight);
            max += weight;
        }

        int left = low;
        int right = max;
        int ans = 0;
        while(left <= right){
            int mid = left + (right-left) / 2;
            if(minWeight(weights, days, mid)){
                ans = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return ans;

    }
    public boolean minWeight(int[] weights,int days,int minWeight){
        int count = 1;
        int sum = 0;
        for(int weight:weights){

            if(sum + weight <= minWeight){
                sum += weight ;
            }else{
                count ++ ;
                sum = weight;
            }

        }
        return count<=days;
    }
    public static void main(String[] args) {
        int[] weights = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;
        Q13 obj = new Q13();
        System.out.println(obj.shipWithinDays(weights,days));
    }
}
