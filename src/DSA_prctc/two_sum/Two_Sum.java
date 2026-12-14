package DSA_prctc.two_sum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Two_Sum {

	static void loops(int[] a, int t) {
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				if (a[i]+a[j]==t) {
					System.out.println(a[i]+" "+a[j]);
				}
			}
		}
	}  
    
public static void main(String[] args) {
	int[] a= {2,3,4,5,6,7,8,9};
	int t=8;
	loops(a,t);

}
  
 
 
}