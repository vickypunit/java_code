import java.io.Console;
class Shape{
void area(){
}
void dimension(){
}
public static void main(String ar[]){
Rectangle r=new Rectangle();
Square sq=new Square();
r.dimension();r.area();
sq.dimension();sq.area();
}
}
class Rectangle extends Shape{
int l,b;
void dimension(){
Console c=System.console();
l=Integer.parseInt(c.readLine("Enter L"));
b=Integer.parseInt(c.readLine("Enter b"));
}
void area(){
System.out.println("Rectangle Area= "+(l*b));
}
}
class Square extends Shape{
int s;
void dimension(){
Console c=System.console();
s=Integer.parseInt(c.readLine("Enter S"));
}
void area(){
System.out.println("Square Area= "+(s*s));
}
}