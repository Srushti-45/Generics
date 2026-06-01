package com.rcb.generics;
import java.util.ArrayList;
import java.util.Iterator;

public class Student {

	int id;
	String name;
	double marks;
	public Student(int id, String name, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
//	@Override
//	public String toString() {
//		System.out.println("Student Id: " +id);
//		System.out.println("Studnet Name: " +name);
//		System.out.println("Student Marks: " +marks);
//		return "";
//	}
	public static void main(String[] args) {
		ArrayList<Student> a1=new ArrayList();
		a1.add(new Student(101,"Virat",345.0));
		a1.add(new Student(102,"Bhuvi",78.0));
		a1.add(new Student(103,"Siraj",89.0));
		
		Iterator<Student> i=a1.iterator();
		while(i.hasNext())
		{
//			System.out.println(i.next().id);
//			System.out.println(i.next().name);
//			System.out.println(i.next().marks);
			Student res=i.next();
			System.out.println(res.id);
			System.out.println(res.name);
			System.out.println(res.marks);
		}
	}
	
}
