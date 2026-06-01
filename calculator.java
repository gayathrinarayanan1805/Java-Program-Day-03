import java.util.Scanner;
class calculator
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
int b = sc.nextInt();
System.out.println("1.Add  2.Sub  3.Mul  4.Div  5.Rem");
System.out.println("Enter your choice:");
int op = sc.nextInt();
switch(op)
{
case 1:
System.out.println("Addition: "+(a+b));
break;
case 2:
System.out.println("Subtraction: "+(a-b));
break;
case 3:
System.out.println("Multiplication: "+(a*b));
break;
case 4:
System.out.println("Division: "+(a/b));
break;
case 5:
System.out.println("Remainder: "+(a%b));
break;
default:
System.out.println("Invalid choice");
}
}
}