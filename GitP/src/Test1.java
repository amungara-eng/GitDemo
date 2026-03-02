import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {
 //  @Test
	public void regular()
	{
		// TODO Auto-generated method stub
		
		//count the number of names starting with alphabets A in list
		ArrayList<String> names=new ArrayList<String>();
		names.add("Anu");
		names.add("John");
		names.add("Arvin");
		names.add("James");
		names.add("Arnav");
		int count=0;
		
		for(int i=0;i<names.size();i++)
		{
			String actual=names.get(i);
			if(actual.startsWith("A"))
			{
				count++;
			}
		}
		System.out.println(count);
	}
  //  @Test
    public void streamFilter()
    {
    	ArrayList<String> names=new ArrayList<String>();
		names.add("Anu");
		names.add("John");
		names.add("Arvin");
		names.add("James");
		names.add("Arnav");
		//there is not life for intermediate op if there is no terminal op
		//terminal operation will execute only if inter op(filter) return true
		//we can create stream
		//how to use filter in Stream API
		
		Long c = names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(c);
		
		Long d = Stream.of("Anupama","John","Arvin","James","Arnav").filter(s->
		{
		  s.startsWith("A");
		  return true;
		  }).count();
		System.out.println(d);
		//print all the names of Arraylist
	//	names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
		
    }
		
		
	//	@Test
	    public void streamMap() {
        ArrayList<String> names = new ArrayList<String>();
        names.add("man");
        names.add("Don");
        names.add("women");
	        // print names which last letter is a with upper case
	        Stream.of("Anupama", "Mungara", "John", "Arvin", "James", "Arnav")
	              .filter(s -> s.endsWith("a"))
	              .map(s -> s.toUpperCase())
	              .forEach(s -> System.out.println(s));
		
          List<String> names1 = Arrays.asList("Arvin","Anupama", "Mungara", "John", "James", "Arnav");
          names1.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
          
          Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
         // newStream.sorted().forEach(s->System.out.println(s));
          boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("James"));
          System.out.println(flag);
          Assert.assertTrue(flag);
		
		 }
		@Test
		public void streamCollect()
		{
			List<String> ls= Stream.of("Arvin","Anupama", "Mungara", "John", "James", "Arnav").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
					.collect(Collectors.toList());
			System.out.println(ls.get(0));
			
			List<Integer> values = Arrays.asList(3,2,2,7,5,1,9,7);
			//print unique number from this array
			//sort the array - 1,2,3,5,7,9
			values.stream().distinct().forEach(s->System.out.println(s));
			List<Integer> li= values.stream().distinct().sorted().collect(Collectors.toList());
			System.out.println(li.get(2));
			
			
		}
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}
