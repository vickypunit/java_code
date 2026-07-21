class X extends Thread{
X(){
start();
}
public static void main(String ar[]){
X f1=new X();
System.out.println(f1);
}
public void run(){
System.out.println("t1");
}
}