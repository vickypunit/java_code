import java.io.Console;
class Prog9{
public static void main(String rg[]){
Console c=System.console();
String n=c.readLine("Enter a Number: ");
int num=Integer.parseInt(n);
System.out.println(num*num);
System.out.println(num*num*num);
}
}
