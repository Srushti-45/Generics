package com.rcb.generics;
import java.util.ArrayList;
import java.util.ListIterator;

public record Program1() {

	public static void main(String[] args) {
		ArrayList<String> name=new ArrayList();
		
		name.add("Virat");
		name.add("Bhuvi");
		name.add("ABD");
		name.add("Rasikdar");
		name.add("Phil salt");
		//name.add(7204387118);
		
		
		for(String o: name)
		{
			System.out.println(o);
		}
		
	}
}
