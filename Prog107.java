class X extends Thread{
X(){
start();
}
public void run(){
for(int i=1;i<=5;i++){
System.out.println("Value of i: "+i +"from Thread X");
}
}
}
class Y extends Thread{
Y(){
start();
}
public void run(){
for(int i=1;i<=5;i++){
System.out.println("Value of i: "+i +"from Thread Y");
}
}
}
class Z extends Thread{
Z(){
start();
}
public void run(){
for(int i=1;i<=5;i++){
System.out.println("Value of i: "+i +"from Thread Z");
}
}
}
class TestThread{
public static void main(String ar[]){
X ob1=new X();
Y ob2=new Y();
Z ob3=new Z();
System.out.println("Exit from main");
}
}