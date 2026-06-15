package java_programs;

import java.util.Hashtable;
import java.util.Vector;

public class hash_table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int arr[]=new int[] {1,2,3,4};
Vector<Integer>v=new Vector();
Hashtable<Integer,String>h=new Hashtable();
v.addElement(1);
v.addElement(2);
h.put(1, "geek");
h.put(2, "4geeks");
System.out.println(arr[0]);
System.out.println(v.elementAt(0));
System.out.println(h.get(1));
} 

}
