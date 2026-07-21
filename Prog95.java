import java.awt.*;
import java.awt.event.*;
class X extends Frame implements ActionListener{
Button b1,b2,b3;
X(){
setFont(new Font("Bookman Old",Font.BOLD,50));
b1=new Button("RED");
b2=new Button("GREEN");
b3=new Button("YELLOW");
b1.setBounds(500,500,600,80);
b2.setBounds(500,600,600,80);
b3.setBounds(500,700,600,80);
add(b1);add(b2);add(b3);
b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);
setLayout(null);
setSize(1500,1000);
setVisible(true);
}
public void actionPerformed(ActionEvent e){
if(e.getSource()==b1)
setBackground(Color.red);
if(e.getSource()==b2)
setBackground(Color.green);
if(e.getSource()==b3)
setBackground(Color.yellow);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}