package DSA_prctc.stack;

import java.util.LinkedList;
import java.util.Queue;

public class stoq {
 Queue<Integer> q1= new LinkedList();
 Queue<Integer> q2 = new LinkedList();
 
 void push(int v) {
	 while(!q1.isEmpty()) {
		 q2.add(q1.poll());
	 }
	 q1.add(v);
 
 while(!q2.isEmpty()) {
	 q1.add(q2.poll());
 }	
}
 void peek() {
	 if(q1.isEmpty()) {
		 System.out.println("no elements present");
	 }
	 System.out.println(q1.peek());
 }
 void disp() {
	 System.out.println("======================================================");
	 for(int x:q1) {
		 System.out.print(x+ " ");
	 }
	 System.out.println();
	 System.out.println("======================================================");
 }
 
 void pop() {
	 if(q1.isEmpty()) {
		 System.out.println("no elements present");
	 }
	 System.out.println(q1.poll());
 }
 
 public static void main(String[] args) {
	stoq st = new stoq();
	st.push(10);st.push(20);st.push(30);st.push(40);st.push(50);
	st.push(60);st.push(70);st.push(80);st.push(90);st.push(100);
	st.disp();
//	st.peek();
	st.pop();st.pop();
	st.disp();
	
}
 
 
 }
 
