import javax.swing.*;
import java.awt.event.*;

public class menuFrame extends JFrame implements ActionListener{
JMenuBar mb;
JMenu file,edit,help;
JMenuItem new1,open,close,exit,cut,copy,paste;
JTextArea ta;


menuFrame(){
super("Menu Creation");

mb= new JMenuBar();
file= new JMenu("File");
edit= new JMenu("Edit");
help= new JMenu("Help");

new1=  new JMenuItem("New");
open= new JMenuItem("Open");
close = new JMenuItem("Close");
exit= new JMenuItem("Exit");
cut = new JMenuItem("Cut");
copy = new JMenuItem("Copy");
paste= new JMenuItem("Paste");
ta= new JTextArea();
JScrollPane sp= new JScrollPane(ta);
add(sp);

file.add(new1);
file.add(open);
file.add(close);
edit.add(cut);
edit.add(copy);
edit.add(paste);
help.add(exit);

mb.add(file);
mb.add(edit);
mb.add(help);
setJMenuBar(mb);

//Add Listener
      cut.addActionListener(this);
      copy.addActionListener(this);
      paste.addActionListener(this);

        setSize(440, 200);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }



  @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==cut){
         ta.cut();
    }
    if(e.getSource()==copy){
         ta.copy();}

    if(e.getSource()==paste){
    ta.paste();}
 }


public static void main(String[] args) {
        new menuFrame();
    } 
}