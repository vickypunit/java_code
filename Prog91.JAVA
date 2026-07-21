import java.awt.*;
class X extends Frame{
Button b;
TextField tf1;
Label l1;
X(){
l1=new Label("Enter your name: ");
b=new Button("CLICK");
tf1=new TextField(20);
add(l1);add(tf1);add(b);
setLayout(new FlowLayout());
setSize(600,300);
setVisible(true);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}