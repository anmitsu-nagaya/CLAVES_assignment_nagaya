package org.example;

public class SortAlgorithms {

  public Integer[] bubbleSort(Integer[] array) {
    int i = 0;
    while (i < array.length - 1) {
      for (int j = 0; j < array.length - 1; j++) {
        if (array[j] > array[j + 1]) {
          int a = array[j];
          array[j] = array[j + 1];
          array[j + 1] = a;
        }
      }
      i = 1 + i;
    }
    return array;
  }

  Integer[] mergeArray(Integer[] array){
    Integer b[];
    b = new Integer[array.length-1];
    int n = array.length-1;
    merge_sort(array,b,0,n);
    return array;
  }

  public void merge_sort(Integer A[], Integer B[], int left, int right) {
    int mid;
    if (left == right || left == right - 1) { return; }
    mid = (left + right) / 2;
    merge_sort(A, B, left, mid);
    merge_sort(A, B, mid, right);
    merge(A, B, left, mid, right);
  };

  public void merge(Integer A[], Integer B[], int left, int mid, int right) {
    int i = left;
    int j = mid;
    int k = 0;
    int l;
    while (i < mid && j < right) {
      if (A[i] <= A[j]) {
        B[k++] = A[i++];
      } else {
        B[k++] = A[j++];
      }
    }
    if (i == mid) {
      while (j < right) {
        B[k++] = A[j++];
      }
    } else {
      while (i < mid) {
        B[k++] = A[i++];
      }
    }
    for (l = 0; l < k; l++) {
      A[left + l] = B[l];
    }
  };


}
