import java.awt.*;
class X extends Frame{
X(){
setSize(900,1000);
setVisible(true);
}
int x=50;
public void paint(Graphics g){
g.fillOval(x,150,200,200);
x++;
try{
Thread.sleep(100);
}catch(InterruptedException e){
}
//repaint();
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}