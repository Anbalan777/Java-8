package Annotation;

import java.lang.reflect.Method;
import java.text.Annotation;

public class Main {
	 
		
		public static void main(String[] args) throws NoSuchMethodException, SecurityException
		{
			Method method=Sampleclass.class.getDeclaredMethod("mymethod",String.class, int.class);
		
			MyAnnotation1 ann= method.getAnnotation(MyAnnotation1.class);
			System.out.println(ann);
		}
}


