package Reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {


	public static void main(String[] args) throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException, InstantiationException, IllegalArgumentException 
	{
	Object e=Data.data("123",23);
	Class<?> classname=e.getClass();
	System.out.println(classname.getClass());
	Method[] method = classname.getDeclaredMethods();
	Constructor<?> constructor = classname.getDeclaredConstructor(String.class,int.class);
	Student  obj= (Student)constructor.newInstance("Sdsd",23);
//	method[1].invoke(e, "EREN",21);
	method[0].invoke(e, null);
	obj.display();
//	Method method=classname.getMethod("display"); 

	
	}
}
/*
1. What is the purpose of Reflection?
Normally, in Java, we know the class, methods and variables when writing our code.

For example:
Student s = new Student();
s.display();


Here:
- We know the class name: Student.
- We know the method name: display().
- We call the method directly.
But imagine a situation where we don't know the class name, method name or field names until runtime.

How can Java inspect that class and execute its methods?

That's where Reflection comes in.

Definition: Java Reflection is an API that allows a program to inspect and interact with classes, methods, constructors and fields dynamically at runtime.
*/