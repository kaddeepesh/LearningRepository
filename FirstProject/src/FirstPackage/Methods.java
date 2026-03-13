package FirstPackage;

public class Methods {

	public static void Try() {
int a = 1; int b = 2;
int total = a + b;
System.out.println(total);} 
	
	
	public static void main(String[] args) {
   Methods.Try();	
				
				
	}
	
	
	//static method = does not require object to be called in main method/
	//SYNTAX = public static void methodName();
	//Syntax to call in main method=ClassName.Methodname();
}
	
	
	
	
	//non-static method = requires object to be called in main method.
	//Syntax = public static void methodName(){       }
	//SYNTAX to create Object = ClassName refName = new ClassName 
	//Syntax to call = Objectref.methodName();



