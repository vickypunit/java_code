import java.awt.*;
class X extends Frame{
Button b[];
X(){
b=new Button[20];
for(int i=0;i<20;i++){
b[i]=new Button("Button "+i);
add(b[i]);
}
setLayout(new FlowLayout(FlowLayout.RIGHT));
setSize(600,300);
setVisible(true);

}
public static void main(String ar[]){
X f1=new X();
f1.setTitle("My Frame1");
}
}