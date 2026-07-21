import java.awt.*;
class X extends Frame{
//Button b1,b2,b3,b4,b5,b6,b7,b8,b9,;
X(){
for(int i=1;i<=20;i++){
add(new Button("Button "+i));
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