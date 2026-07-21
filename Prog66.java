import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s=c.readLine("Enter Mobile Number: ");
if(s.length()!=10)
System.out.println("Invalid Mobile Number");
else
System.out.println(s);
}
}