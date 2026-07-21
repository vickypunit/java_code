import java.awt.*;
class X extends Frame{
Button b1,b2,b3,b4,b5;
X(){
b1=new Button("Button1");
b2=new Button("Button2");
b3=new Button("Button3");
b4=new Button("Button4");
b5=new Button("Button5");
add(b1,BorderLayout.NORTH);add(b2,BorderLayout.SOUTH);
add(b3,BorderLayout.EAST);add(b4,BorderLayout.WEST);
add(b5);
setSize(600,300);
setVisible(true);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}