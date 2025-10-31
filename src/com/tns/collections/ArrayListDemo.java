package com.tns.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Collections;

public class ArrayListDemo {
	public static void main(String[] args) {
		List list1=new ArrayList();//dynamic binidng
		list1.add(10);
        list1.add(20);
        list1.add(true);
        list1.add(false);
        list1.add(20);
        list1.add("Hello");
        list1.add(56.78);
        list1.add('A');
        list1.add(5, "Hi");
        list1.add(20);

        System.out.println("List is " + list1);
        System.out.println("Is list contains 15?"+list1.contains(15));
        list1.remove(false );
        System.out.println(list1);
        System.out.println("Element present at 6th position: "+list1.get(6));
        System.out.println("element removed: "+list1.remove(2));//takes index of element
        System.out.println(list1.addAll(list1));
        System.out.println(list1.getLast());
        System.out.println(list1.getFirst());
        
        //using generic we can create homogenous list
        List<String> names = new ArrayList<String>();

        names.add("Amit");
        names.add("Sumit");
        names.add("Ankit");
        names.add("Rohit");
        names.add("Likshit");
        // names.add(10); // not allowed - heterogeneous element

        System.out.println("Name List is = " + names);
        System.out.println("Is 'Ankit' contained in name list? " + names.contains("Ankit"));

        Collections.reverse(names);
        System.out.println("Reverse Name List is = " + names);

        // Traversing a list
        System.out.println("--------------- Traversing a list ---------------");
        Iterator<String> i = names.iterator();
        while (i.hasNext()) {
            String nm=i.next();
            System.out.println(nm);
            if(nm.equals("Rohit"))
            	i.remove();
	}
        System.out.println("Name list is"+names);
	}
}
