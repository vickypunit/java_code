import java.io.Console;
class Prog14{
String sname;
String roll;
String course;
int sem;
void accept(){
Console c=System.console();
sname=c.readLine("Enter Student Name: ");
roll=c.readLine("Enter Student Roll: ");
course=c.readLine("Enter Student Course: ");
sem=Integer.parseInt(c.readLine("Enter Student Sem: "));
}
void display(){
System.out.println("Student Record: ");
System.out.println(sname+"\t"+course+"\t"+roll+"\t"+sem);
}
public static void main(String rg[]){
Prog14 ob1=new Prog14();
ob1.accept();
ob1.display();
}
}