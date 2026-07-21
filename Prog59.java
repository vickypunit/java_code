class Test1{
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
finally{
System.out.println("Finally Executed");
}
System.out.println("exit");
}
}