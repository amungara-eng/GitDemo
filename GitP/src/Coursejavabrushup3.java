
public class Coursejavabrushup3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// string is an object  //string literal creates one object if it has same text and it refers to the existing one. with new operator, 
		//It creates the new object in the memory space
		//String s = "Selenium Course tutorial";
		String s1 = "Selenium Course tutorial";
		
		// new 
		String s2 = new String("Welcome");
		String s3 = new String("Welcome");
		
		
		String s = "Selenium Course tutorial";
		String[] splittedString = s.split(" ");
		String[] splittedString1 = s.split("Course");
		System.out.println(splittedString1[0]);
		System.out.println(splittedString1[1]);
		//System.out.println(splittedString1[2]);
		System.out.println(splittedString1[1].trim());

		for (int i=0; i<s.length(); i++)
		{
			System.out.println(s.charAt(i));
		}
		//print string in reverse order
		for (int i=s.length()-1; i>=0; i--)
		{
			System.out.println(s.charAt(i));
		}

	}

}
