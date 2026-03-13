package PracticeOne;

public class Practice1 {
	
	
	int method1(int x, int y) {
		
	
		
	    int sum = x + y;
	    
	    return sum;
	}
	
	int method2() {
		
		return method1(55, 55);
		
	}
	
	public static void main(String[] args) {
		
		
		Practice1 call = new Practice1();
		
	int ans = call.method2();
		
		
		System.out.println(ans); 

		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}

