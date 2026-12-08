package Reflection;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {


	public static void main(String[] args) throws NoSuchMethodException, SecurityException, IllegalAccessException, InvocationTargetException 
	{
	Object e=Data.data();
	Class<?> classname=e.getClass();
	System.out.println(classname.getClass());
	Method[] method = classname.getDeclaredMethods();
	method[1].invoke(e, "EREN",21);
	method[0].invoke(e, null);
	
//	Method method=classname.getMethod("display"); 

	
	}
}

