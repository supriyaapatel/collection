package tnscollections;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
public class ListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List ob=new ArrayList<>();
		ob.add(13.65f);
		ob.addLast(7);
		ob.add(4);
		ob.addFirst("abs");
		
		System.out.println(ob);
		boolean c=ob.contains(4);
		System.out.println(c);
		ob.remove(2);
		//Collections.sort(c); 
		System.out.println(ob);
	}

}
