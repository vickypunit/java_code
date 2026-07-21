import java.awt.*;
class X extends Frame{
Button b1,b2;
X(){
b1=new Button("Button1");
b2=new Button("Button2");
add(b1,BorderLayout.NORTH);add(b2);
setSize(600,300);
setVisible(true);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}