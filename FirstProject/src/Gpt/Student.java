package Gpt;

public class Student {
String name;
int marks;


public Student(String n, int m)
{ 
  this.name = n;
  this.marks = m;
}

public static void main(String[] args) {
	
	Student s1 = new Student("Ravi", 56);
	Student s2 = new Student("Raj", 84);
	
	System.out.println(s1.name+ "  " + s1.marks + "  " +s2.name + "  " +s2.marks);
	
	
	
}








}


