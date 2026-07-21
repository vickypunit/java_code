class X extends Thread{
X(){
start();
}
public void run(){
System.out.println("Thread X called");
}
}
class Y extends Thread{
Y(){
start();
}
public void run(){
System.out.println("Thread Y called");
}
}
class Z extends Thread{
Z(){
start();
}
public void run(){
System.out.println("Thread Z called");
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