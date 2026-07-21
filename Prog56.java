import java.io.*;
class Test{
public static void main(String rr[]){
Console c=System.console();
try{
System.out.println("point1");
String s1=c.readLine("Num1: ");
System.out.println("point2");
int num1=Integer.parseInt(s1);
System.out.println("point3");
int num2=Integer.parseInt(c.readLine("Num2: "));
System.out.println("point4");
System.out.println(num1+num2);
System.out.println("point5");
System.out.println(num1-num2);
System.out.println("point6");
System.out.println(num1*num2);
System.out.println("point7");
System.out.println(num1/num2);
System.out.println("point8");
System.out.println(num1%num2);
}
catch(NumberFormatException e1){
System.out.println("The input number is not in digits");
}
System.out.println("exit");
}
}