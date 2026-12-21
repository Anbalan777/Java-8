package Colllections;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;


public class Arraylist {	
	
	
	
	public static void main(String[] args)
	{
		List<Integer> list=new ArrayList<>();
		Stack<Integer> st=new Stack<>();	
		st.push(12);
		st.push(412);
		st.push(1223);
		st.push(124);
		st.pop();
		
		System.out.println(st.peek());;
		
		list.add(10);
		list.add(11);		
		list.add(12);		
		list.add(13);		
		list.add(14);		
		list.add(15);
		list.add(133);
		list.add(13);
		
		System.out.println(list.get(0));
		
		list.set(2, 123);
		list.remove(4);
		System.out.println("size "+list.size());
		System.out.println(list.contains(15));
		list.stream().forEach(System.out::println);
		System.out.println(list.indexOf(13));
		System.out.println(list.lastIndexOf(13));
		List<Integer> sub= list.subList(1, 3);
		sub.stream().forEach(System.out::println);
		list.clear();
	}
}
