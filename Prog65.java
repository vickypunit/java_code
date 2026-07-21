import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s=c.readLine("Enter String: ");
if(s.length()>20)
System.out.println("Invalid String");
else
System.out.println(s);
}
}