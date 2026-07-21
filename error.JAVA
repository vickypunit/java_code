class Prog94 implements Runnable{
public void run(){
System.out.println("void run from prog94");
}
public static void main(String args[]){
Prog94 ob1=new Prog94();
Thread t1=new Thread(ob1);
t1.start();
System.out.println("exit from  main");
}
}
