package pratice;
import java.util.Arrays;

public class Arraydemo {
	public static void main(String args[]) {
	int[] marks=new int[3]; //or int[] marks={78,96,23}
	marks[0]=92;//if we dont intialise it will be assigned null
	marks[1]=88;
	
	//acesssing
	System.out.println(marks[1]);
	
	//array length
	System.out.println(marks.length);
	
	//array sorting
	System.out.println(marks[0]);
    Arrays.sort(marks);
    System.out.println(marks[0]);
    
    //2d array
    int[][] finalmarks= {{35,68},{89,90}};
    System.out.println(finalmarks[0][1]);
}
}
