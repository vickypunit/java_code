import java.awt.*;
class X extends Frame{
X(){
setSize(900,1000);
setVisible(true);
}
public void paint(Graphics g){
g.drawOval(150,150,200,100);
g.setColor(Color.red);
g.fillOval(200,180,30,30);
g.fillOval(300,180,30,30);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}