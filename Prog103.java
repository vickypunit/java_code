import java.awt.*;
import java.awt.event.*;
class X extends Frame{
MenuBar mb;
Menu m1,m2;
MenuItem mi1,mi2,mi3,mi4;
X(){
mb=new MenuBar();
m1=new Menu("MY Menu");
mi1=new MenuItem("Menu Item1");
mi2=new MenuItem("Menu Item2");
m2=new Menu("MY Menu2");
mi3=new MenuItem("Menu Item3");
mi4=new MenuItem("Menu Item4");
m1.add(mi1);m1.add(mi2);
m2.add(mi3);m2.add(mi4);
mb.add(m1);mb.add(m2);
setMenuBar(mb);
setSize(500,300);
setVisible(true);
}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}