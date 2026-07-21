import java.awt.*;
import java.awt.event.*;
class X extends Frame implements ActionListener{
MenuBar mb;
Menu m1,m2;
MenuItem mi1,mi2,mi3,mi4;
X(){
mb=new MenuBar();
m1=new Menu("COLOURS");
mi1=new MenuItem("RED");
mi2=new MenuItem("Green");
m2=new Menu("MY Menu2");
mi3=new MenuItem("OPEN");
mi4=new MenuItem("Menu Item4");
m1.add(mi1);m1.add(mi2);
m2.add(mi3);m2.add(mi4);
mb.add(m1);mb.add(m2);
setMenuBar(mb);
mi1.addActionListener(this);
mi2.addActionListener(this);
mi3.addActionListener(this);
setSize(500,300);
setVisible(true);
}
public void actionPerformed(ActionEvent e){
if(e.getSource()==mi1)
setBackground(Color.red);
if(e.getSource()==mi2)
setBackground(Color.green);
if(e.getSource()==mi3)
new X();
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}