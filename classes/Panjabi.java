package classes;


import java.awt.*;


import javax.swing.*;


import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Panjabi extends JFrame implements ActionListener {


    private Container c;


    private JButton panjabi1;

    private JButton panjabi2;

    private JButton panjabi3;


    private JButton back;

    private JButton order;

    private JLabel title2;
    private JLabel nmpanjabi1;

    private JLabel prpanjabi1;

    private JLabel nmpanjabi2;

    private JLabel prpanjabi2;

    private JLabel nmpanjabi3;

    private JLabel prpanjabi3;


    private JLabel banner;


    private JButton cpanjabi1;

    private JButton cpanjabi2;

    private JButton cpanjabi3;


    private JCheckBox rpanjabi1;

    private JCheckBox rpanjabi2;

    private JCheckBox rpanjabi3;


    private JComboBox<String> bpanjabi1;

    private JComboBox<String> bpanjabi2;

    private JComboBox<String> bpanjabi3;


    private String a[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

    private String b[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

    private String d[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};


    private String f;


    public Panjabi(String user) {
        ImageIcon framelogo     = new ImageIcon("icons/logo.png");
        setIconImage(framelogo.getImage());

        f = user;


        
        Icon panjabi1i = new ImageIcon("icons/panjabi1.png");

        Icon panjabi2i = new ImageIcon("icons/panjabi2.png");

        Icon panjabi3i = new ImageIcon("icons/panjabi3.png");


        setTitle("Panjabi");

        setBounds(0, 0, 900, 600);

        setLayout(null);

        setResizable(false);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);


        c = getContentPane();

        c.setLayout(null);
	    c.setBackground(new Color(255, 204, 153)); 

			
		title2 = new JLabel("EID-AL-ADHA PANJABI COLLECTION ");
        title2.setBounds(200, 5, 500, 50);
        title2.setFont(new Font("Arial Black", Font.PLAIN, 20));
        c.add(title2);


        back = new JButton("Back");

        back.setBounds(145, 500, 150, 50);

        back.setBackground(Color.RED);

        back.setOpaque(true);

        back.addActionListener(this);

        c.add(back);


        order = new JButton("Place Order");

        order.setBounds(625, 500, 150, 50);

        order.setBackground(Color.orange);

        order.setOpaque(true);

        order.addActionListener(this);

        c.add(order);


        panjabi1 = new JButton(panjabi1i);

        panjabi1.setBounds(120, 175, 200, 200);

        panjabi1.addActionListener(this);

        c.add(panjabi1);


        rpanjabi1 = new JCheckBox("Panjabi-1");

        rpanjabi1.setBounds(120, 385, 200, 30);

        rpanjabi1.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(rpanjabi1);


        prpanjabi1 = new JLabel("1950 Tk");

        prpanjabi1.setBounds(150, 415, 150, 20);

        prpanjabi1.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(prpanjabi1);


       bpanjabi1 = new JComboBox<String>(a);

        bpanjabi1.setBounds(120, 445, 70, 20);

        c.add(bpanjabi1);


        nmpanjabi1 = new JLabel("piece");

        nmpanjabi1.setBounds(200, 445, 50, 20);

        nmpanjabi1.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(nmpanjabi1);  


        panjabi2 = new JButton(panjabi2i);

        panjabi2.setBounds(350, 75, 200, 200);

        panjabi2.addActionListener(this);

        c.add(panjabi2);


        rpanjabi2 = new JCheckBox("Panjabi-2");

        rpanjabi2.setBounds(360, 310, 200, 30);

        rpanjabi2.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(rpanjabi2);


        prpanjabi2 = new JLabel("1850 Tk");

        prpanjabi2.setBounds(390, 340, 150, 20);

        prpanjabi2.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(prpanjabi2);


         bpanjabi2 = new JComboBox<String>(b);

        bpanjabi2.setBounds(360, 370, 70, 20);

        c.add(bpanjabi2);


        nmpanjabi2 = new JLabel("piece");
        nmpanjabi2.setBounds(430, 370, 50, 20);
        nmpanjabi2.setFont(new Font("Areal", Font.PLAIN, 15));
        c.add(nmpanjabi2); 
 

        panjabi3 = new JButton(panjabi3i);
        panjabi3.setBounds(600, 175, 200, 200);
        panjabi3.addActionListener(this);
        c.add(panjabi3);


        rpanjabi3 = new JCheckBox("Panjabi-3 ");
        rpanjabi3.setBounds(600, 385, 200, 30);
        rpanjabi3.setFont(new Font("Areal", Font.PLAIN, 15));
        c.add(rpanjabi3);


        prpanjabi3 = new JLabel("1750 Tk");
        prpanjabi3.setBounds(630, 415, 150, 20);
        prpanjabi3.setFont(new Font("Areal", Font.PLAIN, 15));
        c.add(prpanjabi3);


       bpanjabi3 = new JComboBox<String>(b);
        bpanjabi3.setBounds(600, 445, 70, 20);
        c.add(bpanjabi3);


        nmpanjabi3 = new JLabel("piece");
        nmpanjabi3.setBounds(680, 445, 150, 20);
        nmpanjabi3.setFont(new Font("Areal", Font.PLAIN, 15));
        c.add(nmpanjabi3);  


        setVisible(true);


    }


    @Override

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == back) {

            new Clothing(f);

            setVisible(false);
        } else if (e.getSource() == order) {
            double totalAmount = 0;
            double panjabi1Amount = 0;
            double panjabi2Amount = 0;
            double panjabi3Amount = 0;
            int a = 0;
            int b = 0;
            int c = 0;


            if (rpanjabi1.isSelected() == true) {
                a = (bpanjabi1.getSelectedIndex()) + 1;
                panjabi1Amount = a * 1950;
            }
            if (rpanjabi2.isSelected() == true) {
                b = bpanjabi2.getSelectedIndex() + 1;
                panjabi2Amount = b * 1850;
            }
            if (rpanjabi3.isSelected() == true) {
                c = bpanjabi3.getSelectedIndex() + 1;
                panjabi3Amount = c * 1750;
            }

            totalAmount = panjabi1Amount +
                    panjabi2Amount +
                    panjabi3Amount;
            if (totalAmount != 0) {
                int x = JOptionPane.showConfirmDialog(null, "Your Bill = " + totalAmount + " tk. Confirm Order?", " Conformation of Oder", 0);
                if (x == 0) {
                    setVisible(false);
                    new Payment(totalAmount, "Panjabi", f);

                    try {
                        File newfile = new File("data\\Last.txt");
                        newfile.createNewFile();
                        FileWriter file = new FileWriter("data\\Last.txt");

                        file.write("panjabi1--- " + a + " Piece---" + panjabi1Amount + " tk."
                                + "\npanjabi2----" + b + " Piece---" + panjabi2Amount + " tk."
                                + "\npanjabi3---" + c + " Piece---" + panjabi3Amount + " tk."
                                + "\n" + totalAmount + " tk Total.");
                        file.close();

                    } catch (IOException io) {
                        JOptionPane.showMessageDialog(null, "An error Occured and failed to create the file");
                        io.printStackTrace();
                    }

                }
            } else {
                JOptionPane.showMessageDialog(null, "Please select something before placing order!", "Message", 0);
            }
        }

    }

}