import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s=c.readLine("Enter String: ");
System.out.println(s.substring(3));
System.out.println(s.substring(1,5));
System.out.println(s.substring(3,7));
System.out.println("Exit");
}
}