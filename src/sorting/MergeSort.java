package sorting;

public class MergeSort {
    private void mergeSort(int[] a, int start, int end){
        if (start<end){
            int mid = (start+end)/2;
            mergeSort(a, start,mid);
            mergeSort(a,mid+1,end);
            merge(a,start,mid,end);
        }
    }

    private void merge(int[] a, int start, int mid, int end) {

    }
}
