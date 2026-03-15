package StringPrograms;

import java.util.ArrayList;

public class ArrayListProgram
{//It can grow & shrinks automatically.No need to fix size.maintain insertion order.allow duplicate.index based access
	//allows null value .Not threadsafe.internally uses resizable array

	public static void main(String[] args)
	{
		ArrayList a1=new ArrayList();
		a1.add("Vaibhav");//Adding Element heterogeneous
		a1.add(false);
		a1.add(7);
		a1.add('C');
		a1.add(5.5);
		a1.add(null);//null 
		a1.add(null);
		a1.add(7);
		System.out.println(a1);
		
ArrayList<String> al= new ArrayList<>();//Creating ArrayList
al.add("Pune");//Adding Element homogeneous
al.add("Mumbai");
al.add("Latur");
al.add("Delhi");
System.out.println(al);//Printing all AL Element
System.out.println(al.get(2));//Accessing element by index
al.set(3, "USA");//updating an element
System.out.println(al);//Print
al.remove("Mumbai");//remove element
System.out.println(al);//print
System.out.println(al.size());//to know the length/size


	}

}
