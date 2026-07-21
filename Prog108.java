class X extends Thread{
X(){
start();
}
public void run(){
for(int i=1;i<=5;i++){
System.out.println("Value of i: "+i +"from Thread X");
try{
Thread.sleep(1000);
}catch(InterruptedException er){
System.out.println(er);
}
}
}
}

class TestThread{
public static void main(String ar[]){
X ob1=new X();

//System.out.println("Exit from main");
}
}