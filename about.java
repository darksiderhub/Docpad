import javax.swing.*;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.*;


public class about {
        JFrame frame;
     public about() {
        // Create the main frame
         frame = new JFrame("About");
        frame = new JFrame("About us");
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setBounds(500, 200, 640, 500);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("image/windows.png"));
        Image i2 = i1.getImage().getScaledInstance(300, 60, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel l1 = new JLabel(i3);
        l1.setBounds(95, 0, 400, 80);
        frame.add(l1);

        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("image/notebook.png"));
        Image i5 = i4.getImage().getScaledInstance(70, 70, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);

        JLabel l2 = new JLabel(i6);
        l2.setBounds(50, 120, 70, 70);
        frame.add(l2);

        JLabel text = new JLabel(
                "<html><h1>Welcome to Docpad</h1><p>DocPad is a newly introduced tool designed to simplify the process of creating and managing documents. Tailored for both beginners and advanced users, DocPad provides a user-friendly interface that makes document creation effortless while offering a range of powerful customization options.</p><p>@All rights reserved .</p></html>");
        text.setBounds(130, 0, 500, 300);
        // text.setFont(new Font("Helvitica",Font.PLAIN,));

        JButton btn = new JButton("Close");
        btn.setBounds(410, 220, 100, 30);

        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }

        });

        btn.setFocusPainted(false); // Remove the focus border when clicked
        btn.setBorderPainted(true); // Paint the border to match Notepad style
        btn.setContentAreaFilled(false); // Remove the background fill
        btn.setOpaque(true);

        frame.add(text);
        frame.add(btn);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new about();
    }
}