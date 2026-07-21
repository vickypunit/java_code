import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s=c.readLine("Enter String: ");
System.out.println(s.lastIndexOf('b'));
System.out.println(s.lastIndexOf("B"));
System.out.println(s.lastIndexOf("be"));
System.out.println("Exit");
}
}