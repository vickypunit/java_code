import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class X extends JFrame implements ActionListener{
JButton b;
X(){
b=new JButton("Button1");
b.setFont(new Font("Arial",Font.BOLD,50));
add(b);
b.addActionListener(this);
setSize(1000,1500);
setVisible(true);
setLayout(null);
b.setBounds(150,150,500,100);
}
public void actionPerformed(ActionEvent e){
System.out.println("ACtion Event called");
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}