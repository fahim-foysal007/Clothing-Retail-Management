package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Clothing extends JFrame implements ActionListener {

    private Container c;
    private JLabel title, lcat1, lcat3, lcat4, token,lprofile;
    private JButton lgout, profile, bcat1,  bcat3, bcat4,back;
    private String f;
    private JPanel p;

    public Clothing(String user) {
        ImageIcon framelogo = new ImageIcon("icons/logo.png");
        setIconImage(framelogo.getImage());

        f=user;

        Icon icon = new ImageIcon("icons/panjabis.png");
        Icon icon3 = new ImageIcon("icons/shirts.png");
        Icon icon4 = new ImageIcon("icons/pants.png");
        Icon iconl = new ImageIcon("icons/logout.png");
        Icon iconp = new ImageIcon("icons/profile.png");
       
        setTitle("Clothing");
        setBounds(0, 0, 900, 600);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        c = getContentPane();
        c.setLayout(null);
		c.setBackground(new Color(51, 153, 155)); 


        
        title = new JLabel("CHOOSE YOUR DESIRE CLOTHS");
        title.setBounds(200, 5, 500, 50);
        title.setFont(new Font("Arial Black", Font.PLAIN, 25));
        c.add(title);


        lgout = new JButton(iconl);
        lgout.setBounds(750, 5, 60, 60);
        lgout.addActionListener(this);
        c.add(lgout);

        profile = new JButton(iconp);
        profile.setBounds(50, 5, 60, 60);
        profile.addActionListener(this);
        c.add(profile);


        lprofile = new JLabel (user);
        lprofile.setBounds(820, 10, 60, 30);
        lprofile.setForeground(Color.decode("#FFEFD6"));
        lprofile.setBackground(Color.decode("#006400"));
        lprofile.setHorizontalAlignment(JLabel.CENTER);
        lprofile.setOpaque(true);
        c.add(lprofile);


        bcat1 = new JButton(icon);
        bcat1.setBounds(60, 300, 200, 200);
        bcat1.addActionListener(this);
        c.add(bcat1);

        lcat1 = new JLabel("");
        lcat1.setBounds(80, 520, 120, 30);
        lcat1.setFont(new Font("Arial", Font.PLAIN, 20));
        c.add(lcat1);


        bcat3 = new JButton(icon3);
        bcat3.setBounds(350, 150, 200, 200);
        bcat3.addActionListener(this);
        c.add(bcat3);

        lcat3 = new JLabel("");
        lcat3.setBounds(380, 220, 150, 30);
        lcat3.setFont(new Font("Arial", Font.PLAIN, 20));
        c.add(lcat3);

        bcat4 = new JButton(icon4);
        bcat4.setBounds(640, 300, 200, 200);
        bcat4.addActionListener(this);
        c.add(bcat4);

        lcat4 = new JLabel("");
        lcat4.setBounds(680, 520, 150, 30);
        lcat4.setFont(new Font("Arial", Font.PLAIN, 20));
        c.add(lcat4);

        p = new JPanel();
        p.setBounds(0,0, 900, 70);
        p.setBackground(Color.decode("#3373C4"));
        c.add(p);

        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==bcat1){
            new Panjabi(f);
            setVisible(false);
        }
        else if(e.getSource()==bcat3){
            new Shirt(f);
            setVisible(false);
        }
        else if(e.getSource()==bcat4){
            new Pant(f);
            setVisible(false);
        }
        else if (e.getSource()==lgout){
            new CustomerSignIn();
            setVisible(false);
        }
        else if(e.getSource()==profile){
            setVisible(false);
            new UProfile(f);
        }
    }


}

