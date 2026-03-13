package FirstPackage;

public class Loops {
	
	public static void main(String[] args) {
		
	
		//****GPT ASSIGNMENTS**//
		/*1️⃣ Print numbers from 1 to 10 using a for loop
2️⃣ Print numbers from 10 to 1 using a while loop
3️⃣ Print even numbers between 1 and 20
4️⃣ Print the multiplication table of 5*/



for (int i = 1; i<=10; i++)   //simple assignment 1
{ System.out.println(i); }


int x = 10;
while (x>=1)          //simple assignment 2

{System.out.println(x); x--;}


for (int y = 1; y<=20; y++ )

/*{ if (y%2 == 0)                   //simple assignment 3
	{ System.out.println(y + "is an even number");                         
	}
	
else {System.out.println(y + "is an odd number");}  
	
}*/


System.out.println();
System.out.println();



for (int z = 1  ; z <= 20; z++ ) //assignment 3 

{System.out.println(z * 5);}


int p = -1;
while (p > -10)
{System.out.println(p * 112); p--;}

System.out.println();
System.out.println();
System.out.println();

	
/*Assignment - 1️⃣1️⃣ Find the smallest digit in a number

Input: 58921

Output: 1 */

int j = 5; int k = 8; int l = 9; int m = 2; int n = 1;

if (j<k && j<l && j<m && j<n)
{System.out.println(j + " is the smallest number");}

else if (k<j && k<l && k< m && k < n )
{System.out.println(k + " is the smallest number");}

else if (l<j && l<k && l<m && l<n)
{System.out.println(l + " is the smallest number");}

else if (m<j && m<k && m<l && m<n)
{System.out.println(m + " is the smallest number");}

else {System.out.println(n + " is the smallest number");}	


	}
}

