import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s=c.readLine("Enter String: ");
for(int i=0;i<=s.length();i++)
System.out.println(s.charAt(i));
}
}