import java.awt.*;
import javax.swing.*;
class X extends JFrame{
JButton b;
X(){
b=new JButton("Button1");
b.setFont(new Font("Arial",Font.BOLD,50));
add(b);
setSize(1000,1500);
setVisible(true);
setLayout(null);
b.setBounds(150,150,500,100);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}