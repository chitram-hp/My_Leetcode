//747. Largest Number At Least Twice of Others
class largestNumberAtLeastTwice {
    public int dominantIndex(int[] arr) {
        int sec=Integer.MIN_VALUE;
        int lar=Integer.MIN_VALUE;
        for (int i = 0; i <arr.length; i++) {
            if (arr[i] > lar) {
                sec = lar;
                lar = arr[i];
            }
            else if (arr[i] > sec && arr[i] != lar) {
                sec= arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
             if(arr[i]==lar && sec==0) return i;
            if(arr[i]==lar && lar>sec && lar/sec>=2 ){
               return i;
            }
           
        }
        return -1;
    }
}