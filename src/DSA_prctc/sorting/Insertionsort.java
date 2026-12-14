package DSA_prctc.sorting;

import java.util.Arrays;

public class Insertionsort {
	public static void main(String[] args) {
		int[] a= {9,4,5,34,67,99,31,77,1,2};
		for(int i=1;i<a.length;i++) {
			int key=a[i];
			int j=i-1;
			while(j>=0 && a[j]>key) {
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=key;
		}
		System.out.println(Arrays.toString(a));
	}

}
