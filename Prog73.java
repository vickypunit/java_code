import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s=c.readLine("Enter String: ");
System.out.println(s.equals("Hello"));
System.out.println(s.equalsIgnoreCase("Hello"));
System.out.println(s.toUpperCase());
System.out.println(s.toLowerCase());
System.out.println("Exit");
}
}