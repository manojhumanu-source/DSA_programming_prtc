package DSA_prctc.linkedlist;


class node1{
	int data;
	node1 next,prev;
}
class DLL{
	node1 head,tail;
	int size;
	void create(int v) {
		node1 n1=new node1();
		n1.data=v;
		n1.prev=n1.next=null;
		head=tail=n1;
		size=1;
	}
	void insertion(int loc,int v) {
		node1 n1= new node1();
		n1.data=v;
		if(loc==0) {
			n1.next=head;
			n1.prev=null;
			head.prev=n1;
			head=n1;
		}
		else if(loc>=size){
			n1.next=null;
			n1.prev=tail;
		tail=tail.next=n1;
			
		}
		else {
			node1 t=head;
			for(int i=0;i<loc-1;i++) {
				t=t.next;
			}
			n1.next=t.next;
			n1.prev=t;
			t.next=n1;
			n1.next.prev=n1;
		}
		size++;
	}
	 void traversal() {
	        node1 t = head;

	        System.out.print("head --> <--");

	        while(t != null) {
	            System.out.print(t.data + " --> <--");
	            t = t.next;
	        }

	        System.out.println(" tail");
	    }
}
public class double_ll {
    public static void main(String[] args) {
		DLL dll = new DLL();
		dll.create(20);
		dll.insertion(0, 10);
		dll.insertion(2, 30);
		dll.insertion(3, 40);
		dll.insertion(4, 50);
		dll.insertion(5, 60);
		dll.traversal();
		
	}	

}
