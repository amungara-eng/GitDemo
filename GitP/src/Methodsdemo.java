
public class Methodsdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Methodsdemo d = new Methodsdemo();
		String name = d.getdata();
		System.out.println(name);
		Methodademo2 d1 = new Methodademo2();
		d1.getuserdata();
		getdata2();
	}
     
	public String getdata()
	{
		System.out.println("hello world");
		return "Anupama Mungara";
	}
	//When you add static word to the below then this method will belong to class(public class MethodsDemo) not to the object(d.getData())we use only getdata()

	public static String getdata2()
	{
		System.out.println("hello world");
		return "Anupama Mungara";
	}
}
