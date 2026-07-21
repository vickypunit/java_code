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
System.out.println(sname+"\t"+course+"\t"+roll+"\t"+sem);
}
public static void main(String rg[]){
Console c=System.console();
int cnt=Integer.parseInt(c.readLine("How many records want to enter: "));
Prog14 ob[]=new Prog14[cnt];
for(int i=0;i<cnt;i++){
ob[i]=new Prog14();
ob[i].accept();
}
System.out.println("Student Record: ");
for(int i=0;i<cnt;i++)
ob[i].display();
}
}