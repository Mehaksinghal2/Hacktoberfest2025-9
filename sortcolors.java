class Solution {
    public void swap(int[] a,int i,int j){
        int temp=a[i];
        a[i]=a[j];
        a[j]=temp;
    }
    public void sortColors(int[] a) {
    int n=a.length;
    int lo = 0;
    int hi = n - 1;
    int mid = 0;
    while (mid <= hi) {
        switch (a[mid]) {
        case 0:
            swap(a,lo,mid);
            lo++;
            mid++;
            break;
        case 1:
            mid++;
            break;
        case 2:
            swap(a,mid,hi);
            hi--;
            break;
        }
    }
    }
}
