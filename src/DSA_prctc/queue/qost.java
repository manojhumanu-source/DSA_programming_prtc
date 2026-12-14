package DSA_prctc.queue;

import java.util.Stack;

public class qost {
	
	Stack<Integer> s1= new Stack();
	Stack<Integer> s2= new Stack();

	
	
	 void enquene(int v) {
		 while(!s1.isEmpty()) {
			 s2.push(s1.pop());
		 }
		 s1.push(v);
	 
	 while(!s2.isEmpty()) {
		 s1.push(s2.pop());
	 }	
	}
	 void peek() {
		 if(s1.isEmpty()) {
			 System.out.println("no elements present");
		 }
		 System.out.println(s1.peek());
	 }
	 void disp() {
		 System.out.println("======================================================");
		 for(int x:s1) {
			 System.out.print(x+ " ");
		 }
		 System.out.println();
		 System.out.println("======================================================");
	 }
	 
	 void dequene() {
		 if(s1.isEmpty()) {
			 System.out.println("no elements present");
		 }
		 System.out.println(s1.pop());
	 }
	 
	 public static void main(String[] args) {
		qost q=new qost();
		q.enquene(21);q.enquene(31);q.enquene(41);q.enquene(51);q.enquene(61);
		q.enquene(71);q.enquene(81);q.enquene(91);q.enquene(101);q.enquene(111);
		q.disp();
		q.dequene();
		q.disp();
		
	}
	 
	 
	 }
	 



