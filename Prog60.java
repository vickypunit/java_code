class Test{
public static void main(String rr[]){
try{
System.out.println("point1");
String s1=rr[0];
System.out.println("point2");
int num1=Integer.parseInt(s1);
System.out.println("point3");
int num2=Integer.parseInt(rr[1]);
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
catch(ArithmeticException e1){
System.out.println("The input number2 can not be zero");
}
catch(Exception e1){
System.out.println(e1);
}
finally{
System.out.println("finally executed");
}
System.out.println("exit");
}
}