package DSA_prctc.linkedlist;

class node{
	int data;
	node next;
}
class CSLL{
	node head;
	node tail;
	int size;
	
	void create(int v) {
		node n= new node();
		n.data=v;
		n.next=n;
		head=tail=n;
		size=1;
	}
	void insert(int loc,int v) {
		if(head==null) {
			create(v);
			return;
		}
		node n = new node();
		n.data=v;
		
		//insertion at first
		
		if(loc==0) {
			n.next=head;
			head=n;
			tail.next=head;
			
		}
		
		//insertion at last
		else if(loc>=size) {
			n.next=head;
			tail=tail.next=n;
		}
		//insertion at middle
		else {
			node temp=head;
			for(int i=0;i<loc-1;i++) {
				temp=temp.next;
				temp.next=n;
			}
			size++;
		}
	}
	
	
	void traversal() {
		if(head==null) {
			System.out.println("there are no values");
			return;
		}
		node t=head;
		System.out.print("head->");
		
		do {
			System.out.print(t.data+" ->");
			t=t.next;
		}while(t!=head);
		System.out.println("tail->head");
	}
	
	
	void search(int v) {
		node t= head;
		int i=0;
		do {
			if(t.data==v) {
				System.out.println("the value found at " +i+" position");
				return;
			}
			t=t.next;
			i++;
		}while(t!=head);
		System.out.println("the value not found");
	}
}

public class Circular_LL {
	public static void main(String[] args) {
		CSLL cl= new CSLL();
		cl.create(10);
		cl.insert(1,20);
		cl.insert(2, 30);
		cl.insert(3, 40);
		cl.traversal();
		cl.search(50);
	}

}
