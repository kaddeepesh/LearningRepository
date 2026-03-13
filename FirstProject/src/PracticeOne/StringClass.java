package PracticeOne;

public class StringClass {

static	String name = "Shanaya";
	
	
	public static void main(String[] args) {
		
		System.out.println(name.charAt(5)); //charAt to find char on that index
		
		
		String concatdemo = name + " Love";
		
		System.out.println(concatdemo); //concat demo
		
	     System.out.println(concatdemo.length()); //length demo
	     
	    String one = "Rajendra Dharamdas";
	    String two = "raj";
	 
		System.out.println(one.equals(two)); //equals demo
		
		System.out.println(one.equalsIgnoreCase(two)); //ignore casing equals
		
		
		System.out.println(one.substring(2)); //substring helps to ignore the given indexes
		
		
		 System.out.println(one.replace("Dharamdas", "Devdas"));//replace characters in string
		
		System.out.println(one.indexOf('D')); //finds index of character
		
		
		System.out.println(one.contains("ramdas")); //checks if contains those characters.
		
	
    
        	 
	
      
         
         
         
         
         
         
         
         
         
         
        	 
         
         
        	 
         
           
      
		
	}
	
	
	
}
