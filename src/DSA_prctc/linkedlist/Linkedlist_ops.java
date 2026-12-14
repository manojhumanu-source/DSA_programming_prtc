package DSA_prctc.linkedlist;


class Node {
    int data;
    Node next;
}

class SLL {

    Node head;
    Node tail;
    int size;

    // Create first node
    void create(int v) {
        Node n = new Node();
        n.data = v;
        n.next = null;

        head = tail = n;
        size = 1;
    }

    // Insert node at given location
    void insert(int loc, int val) {

        if(head == null) {
            create(val);
            return;
        }

        Node n = new Node();
        n.data = val;
        n.next = null;

        // Insertion at first
        if(loc == 0) {
            n.next = head;
            head = n;
        }

        // Insertion at last
        else if(loc >= size) {
            tail.next = n;
            tail = n;
        }

        // Insertion at middle
        else {
            Node temp = head;

            for(int i = 0; i < loc - 1; i++) {
                temp = temp.next;
            }

            n.next = temp.next;
            temp.next = n;
        }

        size++;
    }

    // Traversal
    void traversal() {
        Node t = head;

        System.out.print("head --> ");

        while(t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }

        System.out.println("--> tail");
    }
    
    void search(int v) {
    	Node t= head;
    	int i=0;
    	while(t!=null) {
    		if(t.data==v) {
    			System.out.print("the value is present in   "+i+" loc");
    			return;
    		}
    		t=t.next;
    		i++;
    	}
    	System.out.println("the value not found");
    }
    void delete(int loc) {
    	if(head==null) {
    		System.out.println("there are no values");
    		return;
    	}
    	if(head==tail) {
    		head=tail=null;
    		size=0;
    		return;
    	}
    	if(loc==0) {
    		head=head.next;
    		size--;
    		return;
    		
    	}
    	if(loc==size-1) {
    		Node temp=head;
    		while(temp.next!=tail) {
    			temp=temp.next;
    		}
    		temp.next=null;
    		tail=temp;
    		size--;
    		return;
    	}
    	Node t=head;
    	for(int i=0;i<loc-1;i++) {
    		t=t.next;
    	}
    	t.next=t.next.next;
    	size--;
    }
    void reverse() {
    	Node prev=null,next=null,cur=head;
    	tail=head;
    	while(cur!=null) {
    		next=cur.next;
    		cur.next=prev;
    		prev=cur;
    		cur=next;
    	}
    	head=prev;
    }

}

public class Linkedlist_ops {

    public static void main(String[] args) {

        SLL sl = new SLL();

        sl.create(10);

        sl.insert(0, 20);
        sl.insert(1, 30);
        sl.insert(2, 40);
        sl.insert(1, 50);

        sl.traversal();

        sl.search(40);
        sl.delete(0);
        sl.traversal();
        sl.reverse();
    }
}