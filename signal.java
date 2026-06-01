import java.util.Scanner;
class signal
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter signal:");
String oper = sc.next();
switch(oper)
{
case "R":
System.out.println("Stop");
break;
case "Y":
System.out.println("Wait");
break;
case "G":
System.out.println("Go");
break;
default:
System.out.println("Invalid choice");
}
}
}