import java.awt.*;
class X extends Frame{
X(){
setSize(1000,800);
setVisible(true);
//setBackground(Color.yellow);
setBackground(new Color(70,45,44));
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
X f2=new X();
f2.setSize(1500,200);
f2.setBackground(Color.red);
f2.setTitle("My Frame2");
}
}