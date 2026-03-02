
public class Coursejavabrushup1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int myNum = 5;

		String website = "Rahul Shetty Academy";
        char letter = 'r';
        double dec = 5.99;boolean myCard = true;
		
		System.out.println(myNum + "is the value stored in the myNum variable");
        System.out.println(website);
		
		//Arrays -

		int[] arr = new int[5];// 5, 10
        arr[0] = 1;
        arr[1] = 2;
        arr[2]= 4;
        arr[3]= 5;
        arr[4]= 6;

        int[] arr2 = {1,2,4,5,6,7,8,9,10,122};
        System.out.println(arr[3]);
        System.out.println(arr2[0]);
        
      //for loop arr.length - 5

      for(int i = 0; i< arr.length; i++) //4

      {

        System.out.println(arr[i]);
       }
      String[] name = {"John", "Andrew", "Jack"};
      for(int i = 0; i < name.length; i++)
      {
      System.out.println(name[i]);
      }

      for (String s :name)
      {
    	  System.out.println(s);
      }
      
      for(int  i = name.length -1; i >= 0; i--)
      {
    	  System.out.println(name[i]);
      }
      
      
	}

}
