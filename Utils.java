import java.util.ArrayList;

/**
 * class Utils.
 */
public class Utils {

    /**
     * median method.
     * @param l E type
     * @param r E type
     * @param m E type
     * @param <E> E 
     * @return the middle element, as specified by compareTo.
     */
    public static <E extends Comparable<E>> E median(E l, E r, E m) {
        if (l.compareTo(r) < 0 && l.compareTo(m) > 0 
            || l.compareTo(r) > 0 && l.compareTo(m) < 0) {
            return l;
        }
        else if (r.compareTo(l) < 0 && r.compareTo(m) > 0 
            || r.compareTo(l) > 0 && r.compareTo(m) < 0) {
            return r;
        }
        return m;
    }

    /** 
     * Implements the median-of-tree pivot selection. 
     * @param <E> extends Comparable
     * @param arr   the array to select three elements from 
     * @param lo    the location of the first element
     * @param hi    the location of the second element 
     * @return      the index of the median element (lo, hi, or mid)
    */
    public static <E extends Comparable<E>> int 
        medianOfThree(ArrayList<E> arr, int lo, int hi) {
        int mid = lo + (hi - lo) / 2;
        E loVal = arr.get(lo);
        E midVal = arr.get(mid);
        E hiVal = arr.get(hi);
        if (loVal.compareTo(midVal) < 0 
            && loVal.compareTo(hiVal) > 0 || loVal.compareTo(midVal) > 0 
            && loVal.compareTo(hiVal) < 0) {
            return lo;
        }
        else if (midVal.compareTo(loVal) < 0 && midVal.compareTo(hiVal) > 0 
            || midVal.compareTo(loVal) > 0 && midVal.compareTo(hiVal) < 0) {
            return mid;
        }
        return hi;
    }

    /**
     * method swap.
     * @param arr ArrayList<E>
     * @param <E> extends Comparable
     * @param i int
     * @param j int
     * Swaps the elements in locations i and j in arr
     */
    public static <E extends Comparable<E>> void swap(
        ArrayList<E> arr, int i, int j) {
        E temp = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, temp);
    }

    /**
     * partitionPivot method.
     * @param <E> extends Comparable
     * @param arr ArrayList<E>
     * @param lo int
     * @param hi int
     * @return leftHigh
     * Given an arr, find a pivot using the medianOfThree method.
     * Follow the quicksort algorithm using leftHigh and rightLow markers.
     */
    public static <E extends Comparable<E>> int partitionPivot(
        ArrayList<E> arr, int lo, int hi) {
        int pivot = medianOfThree(arr, lo, hi);
        E pivotVal = arr.get(pivot);
        
        swap(arr, pivot, hi);

        int leftHigh = lo;
        int rightLow = hi - 1;

        while (rightLow >= leftHigh) {
            while (leftHigh <= rightLow && 
                arr.get(leftHigh).compareTo(pivotVal) < 0) {
                leftHigh++;
            }
            while (rightLow >= leftHigh &&
                arr.get(rightLow).compareTo(pivotVal) > 0) {
                rightLow--;
            }
            if (leftHigh > rightLow) {
                break;
            }
            swap(arr, leftHigh, rightLow);
            leftHigh++;
            rightLow--;
        }
        swap(arr, leftHigh, hi);
        return leftHigh;
    }

    /**
     * quickSort method.
     * @param <E> extends Comparable
     * @param arr ArrayList<E>
     * @param left int
     * @param right int
     */
    public static <E extends Comparable<E>> void quickSort(
        ArrayList<E> arr, int left, int right) {
        if (left < right) {
            int pivot = partitionPivot(arr, left, right);
            quickSort(arr, left, pivot - 1);
            quickSort(arr, pivot + 1, right);
        }
    }


    /**
     * quickSort method.
     * @param <E> extends Comparable
     * @param arr ArrayList<E>
     */
    public static <E extends Comparable<E>> void quickSort(ArrayList<E> arr) {
        quickSort(arr, 0, arr.size() - 1);
    }
}
