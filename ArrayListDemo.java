package tnscollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <Integer> list=new ArrayList<Integer>();
		
		System.out.println("the size of the arraylist "+list.isEmpty());
		System.out.println("the size of the arraylist "+list.size());
		list.add(22);
		list.add(22);
		list.add(7);
		list.add(2221);
		list.add(null);
		//Collections.sort(list);
		//System.out.println(list);
		System.out.println("the size of the arraylist " +list.size());
		System.out.println(list);
		System.out.println(list.contains(55));
		list.remove(1);
		System.out.println(list);
		System.out.println("element at the position "+list.get(0) );
		
		List<String>s=new ArrayList<String>();
		s.add("bang");
		s.add("mysore");
		s.add("delhi");
		System.out.println(s);
		Collections.sort(s);
		System.out.println(s);
		
		
	}

}
