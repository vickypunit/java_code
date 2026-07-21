import java.io.*;
class X{
public static void main(String ar[]){
Console c=System.console();
String s1=c.readLine("Enter a sentence: ");
String s2=c.readLine("Enter Search String: ");
if(s1.indexOf(s2)==-1)
System.out.println("Search string not found");
else
System.out.println("Search string found");
System.out.println("Exit");
}
}