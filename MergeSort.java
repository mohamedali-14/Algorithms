import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {

        int[] R = {1, 2, 3, 4, 5};
        int[] Q = {6, 7, 8, 9, 10, 11};
        int[] T = {2, 1, 3, 4, 8, 5, 1, 5, 6, 7, 3};
        mergeSort(T, 0, T.length - 1);
        System.out.println(Arrays.toString(T));
        System.out.println("merged :" + Arrays.toString(merge(R, Q)));

    }

    public static void mergeSort(int s[], int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(s, l, m);
            mergeSort(s, m + 1, r);
            merge2(s, l, m, r);
        }

    }

    public static void merge2(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++)
            left[i] = arr[l + i];
        for (int j = 0; j < n2; j++)
            right[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                arr[k] = left[i++];
            } else {
                arr[k] = right[j++];
            }
            k++;
        }

        while (i < n1) {
            arr[k++] = left[i++];
        }

        while (j < n2) {
            arr[k++] = right[j++];
        }
    }

    public static int[] merge(int[] arr1, int[] arr2) {
        int[] arr3 = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                arr3[k] = arr1[i++];
            } else {
                arr3[k] = arr2[j++];
            }
            k++;
        }
        while (i < arr1.length) {
            arr3[k++] = arr1[i++];
        }
        while (j < arr2.length) {
            arr3[k++] = arr2[j++];
        }
        return arr3;
    }


}

