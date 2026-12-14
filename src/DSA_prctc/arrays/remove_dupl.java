package DSA_prctc.arrays;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class remove_dupl {
	public static void main(String[] args) {
		int[] a= {10,10,1,30,13};
//		for(int i=0;i<a.length;i++) {
//			boolean dup=false;
//			for(int j=0;j<i;j++) {
//			if(a[i]==a[j]) {
//				dup=true;
//			break;
//			}
//		}
//		
//		if(!dup) {
//		System.out.print(a[i]+" ");
//		
//		}
//		}
		
		
		
//		
//		LinkedHashSet<Integer> lh=new LinkedHashSet<>();
//		for(int i=0;i<a.length;i++) {
//			lh.add(a[i]);
//		}
//		
//		for(int x:lh) {
//			System.out.print(x+ " ");
//		}
		
//		for(int i=0;i<a.length;i++) {
//			int min=i;
//			for(int j=i+1;j<a.length;j++) {
//				if(a[j]<a[min]) {
//					min=j;
//				}
//			}
//			int t=a[i];
//			a[i]=a[min];
//			a[min]=t;
//		}
//		for(int x:a) {
//			System.out.print(x+ "  ");
//		}
//		
		
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				if(a[j]>a[j+1]) {
					int t=a[j];
					a[j]=a[j+1];
					a[j+1]=t;
				}
			}
		}
		for(int x:a) {
			System.out.print(x+ "  ");
	} 
		
}}
