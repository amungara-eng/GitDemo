import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Coursejavabrushup2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		int[] arr2 = {1,2,4,5,6,7,8,9,10,122};
		//2,4,6,6,10,122
		for( int i = 0; i<arr2.length; i++)
		{
			if (arr2[i] % 2 == 0)
        {
        	System.out.println(arr2[i]);
        	break;
        }
			else
		{
			System.out.println(arr2[i] + "number is not multiple of 2");
		}
		}
		
		//create object of the class - object.method. index(0) is anu but i removed that, when you print index 1, it prints selenium
		ArrayList<String> a = new ArrayList<String>();
		a.add("Anu");
		a.add("M");
		a.add("Selenium");
		a.add("Academy");
		a.remove(0);
		System.out.println(a.get(1));
		
		for (int i= 0; i<a.size(); i++)
		{
			System.out.println(a.get(i));
		}
		   System.out.println("******");
		for (String val :a)
		{
			System.out.println(val);
		}
		//Items present in Arraylist or not
		System.out.println(a.contains("Selenium"));
		System.out.println(a.contains("computer"));
		//Convert array name into Arraylist
		String[] name = {"John", "Andrew", "Jack"};
		List<String> nameArrayList = Arrays.asList(name);
		System.out.println(nameArrayList.contains("Selenium"));
		System.out.println(nameArrayList.contains("John"));
		System.out.println(nameArrayList);
		
		
		
	}

}
