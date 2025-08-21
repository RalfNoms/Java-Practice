package shortandbucket;
import java.util.LinkedList;
import java.util.Scanner;

import shortandbucket.Singlell.Node;
import shortandbucket.StudentList.ListNode;

public class BinaryTrees implements Comparable<LinkedList> {
	
	static class Node {
		
		int value;
		
		Node left, right;

		
		Node(int value) {
			this.value = value;
			
			left = null;
			right = null;
		}
	}
	
	public void insert(Node node, int value) {
		if (value < node.value) {
			if (node.left != null) {
				insert(node.left, value);
			} else {
				System.out.println("Inserted " + value + " to left of " + node.value);
				node.left = new Node(value);
			}
		} else if (value > node.value) {
			if (node.right != null) {
				insert(node.right, value);
			} else {
				System.out.println("Inserted " + value + " to right of " + node.value);
				node.right = new Node(value);
			}
		}
	}
	public void traverseInOrder(Node node) {
		if (node != null) {
			traverseInOrder(node.left);
			System.out.print(" " + node.value);
			traverseInOrder(node.right);
		}
	}

	public void traversePreOrder(Node node) {
		if (node != null) {
			System.out.print(" " + node.value);
			traversePreOrder(node.left);
			traversePreOrder(node.right);
		}
	}

	public void traversePostOrder(Node node) {
		if (node != null) {
			traversePostOrder(node.left);
			traversePostOrder(node.right);
			System.out.print(" " + node.value);
		}
	}

	Node search(int key, Node node) {
		if (node != null) {
			if (key == node.value) {
				System.out.println("The value " + key + " is found!");
				return node;
			} else {
				if (key < node.value)
					return search(key, node.left);
				else
					return search(key, node.right);
			}
		} else {
			System.out.println("Data not found!");
			return null;
		}
	}

	int minValue(Node node) {
		int minv = node.value;
		while (node.left != null) {
			minv = node.left.value;
			node = node.left;
		}
		return minv;
	}

	
	Node deleteRec(int key, Node node) {
		
		if (node == null)
			return node;

		
		if (key < node.value)
			node.left = deleteRec(key, node.left);
		else if (key > node.value)
			node.right = deleteRec(key, node.right);
		else {
			
			if (node.left == null)
				return node.right;
			else if (node.right == null)
				return node.left;
			node.value = minValue(node.right);
			node.right = deleteRec(node.value, node.right);
		}

		return node;
	}

	public static void main(String args[]) {

		Scanner scanner = new Scanner(System.in);

		BinaryTrees tree = new BinaryTrees();
		
		Node root = new Node(10);

		int choice;
		do {
			try {
			System.out.println("===================================");
			System.out.println("LinkedList & Binary Trees");
			System.out.println("Choose which Data Structure you would like to use: ");
			System.out.println("\n1. LinkedList \n2. Binary Tree \n3. Exit Program");
			}catch (Exception e) {
				
			System.out.println();
			}
			System.out.print("\nEnter Choice:__");
			System.out.println("\n====================================");
			choice = scanner.nextInt();
			
			System.out.println("======================================");
			System.out.println(" Node Count " + root.value);
			System.out.println("\n1. Add node \n2. Delete \n3. Terminate the program");
			System.out.print("Enter your choice:__");
			System.out.println("\n====================================");
			choice = scanner.nextInt();
			if (choice == 1) {
				System.out.println("Add Node: ");
				int value = scanner.nextInt();
				tree.insert(root, value);
			}
			if (choice == 2) {
				System.out.println("Delete Node:");
				int searchValue = scanner.nextInt();
				tree.deleteRec(searchValue, root);
			}
			if (choice == 3) {
				System.out.println("The System has been termminated\n");
				System.exit(0);
				break;
			}
			System.out.print("\nTraversing tree pre order");
			tree.traversePreOrder(root);
			System.out.print("\nTraversing tree in order");
			tree.traverseInOrder(root);
			System.out.print("\nTraversing tree post order");
			tree.traversePostOrder(root);
		} while (true);
		
		
		class LinkedList{
			
		}
		
		class Node{
			int data;
			Node next;
			Node head;
			Node temp;
			Node tail;
			public Node(int data)
			{
				this.data=data;
				next=null;
				
			}
			public void insertFront(int data) {
				Node n=new Node(data);
				n.next=head;
				head=n;

				}
			public void insertAtPosition(Node prev, int data) {
				Node n= new Node(data);
				Node temp;
				temp=prev.next;
				prev.next=n;
				n.next=temp;
			}
			public void insertEnd( int data) {
				Node n=new Node(data);
				Node prev=null;
				while(temp!=null) {
					prev=temp;
					temp=temp.next;
				}
				prev.next=n;
				n.next=null;
				
			}
			
			public void push(int new_data) {
				Node new_Node = new Node(new_data);
				new_Node.next = head;
				head = new_Node;
			}
			public int getCount() {
				Node temp = head;
				int count = 0;
				while(temp!=null) {
					count++;
					temp=temp.next;
				}
				return getCount();
				
			}
			
			
		}
		
		
		do {
			
			LinkedList list = new LinkedList();
			Scanner in = new Scanner(System.in);
			System.out.println("======================================");
			System.out.println("LINKED LIST");
			System.out.println("Node Count: "   );
			System.out.println("Elements: "    );
			
			System.out.println("\n1. Insert at First");
			System.out.println("2. Insert at Position");
			System.out.println("3. Insert at Last");
			System.out.println("4. Delete First");
			System.out.println("5. Delete Value");
			System.out.println("6. Delete Last");
			System.out.println("7. Insert at Firts");
			System.out.print("Enter Choice:__");
			choice = in.nextInt();
			System.out.println("======================================");
			switch (choice) {
			case 1:
				
			}
			
			
			
			
			
			
			
			
		}while (choice!=7);
			
		
	}

	
	
	
	
	
	
	
	
	
	
	

	@Override
	public int compareTo(LinkedList o) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	
	
}
