package com.rcb.generics;

import java.util.ArrayList;
import java.util.Iterator;

public class Proram2 {

	public static void main(String[] args) {
		ArrayList<Double> price=new ArrayList();
		
		price.add(10000.0);
		price.add(20000.0);
		price.add(30000.0);
		price.add(40000.0);
		price.add(50000.0);
		
		
		Iterator<Double> ref=price.iterator();
		
		while(ref.hasNext())
		{
			Double d=ref.next();
			System.out.println(ref.next());
		}
		
//		for(Double o: price)                   //Double or Object 
//		{
//			System.out.println(o);
//		}
	}
}
