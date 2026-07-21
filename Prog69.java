import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s=c.readLine("Enter String: ");
for(int i=s.length()-1;i>=0;i--)
System.out.print(s.charAt(i));
}
}