package tnscollections;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList <Integer> list=new LinkedList<Integer>();
		System.out.println("the size of the arraylist "+list.isEmpty());
		System.out.println("the size of the arraylist "+list.size());
		list.add(13);
		list.addLast(7);
		list.add(4);
		list.addFirst(86);
		System.out.println("the size of the arraylist " +list.size());
		System.out.println(list);
		/*
		 * list.clear(); System.out.println("the size of the arraylist " +list.size());
		 * System.out.println(list);
		 */
		System.out.println(list.get(2));
		List<String>s=new ArrayList<String>();
		s.add("bang");
		s.add("mysore");
		s.add("delhi");
		System.out.println(s);
		Collections.sort(s);
		System.out.println(s);
	}

}
