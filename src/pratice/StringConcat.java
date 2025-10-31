package pratice;

public class StringConcat {
	public static void main(String args[]) {
		
	    String name1="Aman gupta";
	    String name2="Shrey";
     	String name3=name1 + " and "+ name2;
     	System.out.println(name3);
     	//To check at which position is char present
     	System.out.println("At third position char present is: "+name2.charAt(2));
     	//to check length
     	System.out.println("Length of final string is: "+name3.length());
     	//To replace character-replace function cannot change original string as strings are immutable
     	String name4=name2.replace('S', 'T');
     	System.out.println(name4);
     	//to get substring
     	System.out.println(name1.substring(0,4));
     	System.out.println(name3.substring(5,10));
     	
	}

}
