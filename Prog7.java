
import java.io.*;
class Prog7{
public static void main(String rg[]){
Console c=System.console();
String fn=c.readLine("Enter your First name: ");
String mn=c.readLine("Enter your Middle name: ");
String ln=c.readLine("Enter your Last name: ");
System.out.println("Full Name is: "+(fn+" "+mn+" "+ln));
}
}
