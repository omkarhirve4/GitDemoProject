import java.util.Scanner;
import java.util.function.Predicate;
//Using traditional way
/*interface I1
{
	public boolean test(int no);
}

class A implements I1
{
	public boolean test(int no)
	{
		return no%2==0;
	}
}

public class Main {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		A a=new A();
		System.out.println(a.test(11));

	}

}*/

/*
//using Lamda 
interface I2
{
	public boolean test(int no);
}

class Main
{
public static void main(String args[])
{
	 I2 obj=no -> no%2==0;

	System.out.println(obj.test(13));
	
}
}*/

//By using predicate 

/*class Main
{

public static void main(String args[])
{
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Number");
	int no1 = sc.nextInt();
	
	 Predicate<Integer> obj=no -> no%2==0;

	System.out.println(obj.test(no1));
	
}
}*/

class Main
{

public static void main(String args[])
{
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter String -");
	String name = sc.next();
	 Predicate<String> obj=no -> 
	 {
		 if(name.length()>=5)
		 {
		 System.out.println("Your password is Strong updated code");
		 }
		 else
		 {
	      System.out.println("OOPS !!! Your password is weak");

		 }
		 return (name.length()>=5);  
	 
	 };
             obj.test(name);
	
}
}
