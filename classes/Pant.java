package classes;


import java.awt.*;


import javax.swing.*;


import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Pant extends JFrame implements ActionListener {


    private Container c;


    private JButton pant1;

    private JButton pant2;

    private JButton pant3;


    private JButton back;

    private JButton order;

	private JLabel title2;
    private JLabel nmpant1;

    private JLabel prpant1;

    private JLabel nmpant2;

    private JLabel prpant2;

    private JLabel nmpant3;

    private JLabel prpant3;



    private JButton cpant1;

    private JButton cpant2;

    private JButton cpant3;


    private JCheckBox rpant1;

    private JCheckBox rpant2;

    private JCheckBox rpant3;


    private JComboBox<String> bpant1;

    private JComboBox<String> bpant2;

    private JComboBox<String> bpant3;


    private String a[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

    private String b[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

    private String d[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};


    private String f;


    public Pant(String user) {

        ImageIcon framelogo     = new ImageIcon("icons/logo.png");
        setIconImage(framelogo.getImage());


        f = user;


       

        Icon pant1i = new ImageIcon("icons/pant1.png");

        Icon pant2i = new ImageIcon("icons/pant2.png");

        Icon pant3i = new ImageIcon("icons/pant3.png");


        setTitle("Pant");

        setBounds(0, 0, 900, 600);

        setLayout(null);

        setResizable(false);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);


        c = getContentPane();

        c.setLayout(null);

        c.setBackground(new Color(255, 255,204));
		title2 = new JLabel("EID-AL-ADHA PANTS COLLECTION ");
        title2.setBounds(200, 5, 500, 50);
        title2.setFont(new Font("Arial Black", Font.PLAIN, 25));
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



        pant1 = new JButton(pant1i);

        pant1.setBounds(120, 175, 200, 200);

        pant1.addActionListener(this);

        c.add(pant1);


        rpant1 = new JCheckBox("Pant-1");

        rpant1.setBounds(120, 385, 200, 30);

        rpant1.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(rpant1);


        prpant1 = new JLabel("1400 Tk");

        prpant1.setBounds(150, 415, 150, 20);

        prpant1.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(prpant1);


        bpant1 = new JComboBox<String>(a);

        bpant1.setBounds(120, 445, 70, 20);

        c.add(bpant1);


        nmpant1 = new JLabel("peice");

        nmpant1.setBounds(200, 445, 50, 20);

        nmpant1.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(nmpant1);

		pant2 = new JButton(pant2i);

        pant2.setBounds(350, 75, 200, 200);

        pant2.addActionListener(this);

        c.add(pant2);


        rpant2 = new JCheckBox("Pant-2");

        rpant2.setBounds(360, 310, 200, 30);

        rpant2.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(rpant2);


        prpant2 = new JLabel("1850 Tk");

        prpant2.setBounds(390, 340, 150, 20);

        prpant2.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(prpant2);


         bpant2 = new JComboBox<String>(b);

        bpant2.setBounds(360, 370, 70, 20);

        c.add(bpant2);


        nmpant2 = new JLabel("piece");
        nmpant2.setBounds(430, 370, 50, 20);
        nmpant2.setFont(new Font("Areal", Font.PLAIN, 15));
        c.add(nmpant2); 
        


       


        pant3 = new JButton(pant3i);

        pant3.setBounds(600, 175, 200, 200);

        pant3.addActionListener(this);

        c.add(pant3);


        rpant3 = new JCheckBox("Pant-3");

        rpant3.setBounds(600, 385, 200, 30);

        rpant3.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(rpant3);


        prpant3 = new JLabel("1650 Tk");

        prpant3.setBounds(630, 415, 150, 20);

        prpant3.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(prpant3);


        bpant3 = new JComboBox<String>(b);

        bpant3.setBounds(600, 445, 70, 20);

        c.add(bpant3);


        nmpant3 = new JLabel("Peice");

        nmpant3.setBounds(680, 445, 150, 20);

        nmpant3.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(nmpant3);


        setVisible(true);


    }


    @Override

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == back) {

            new Clothing(f);

            setVisible(false);

        } else if (e.getSource() == order) {
            double totalAmount = 0;
            double pant1amount = 0;
            double pant2amount = 0;
            double pant3amount = 0;
            int a = 0;
            int b = 0;
            int c = 0;


            if (rpant1.isSelected() == true) {
                a = (bpant1.getSelectedIndex()) + 1;
                pant1amount = a * 1400;
            }
            if (rpant2.isSelected() == true) {
                b = bpant2.getSelectedIndex() + 1;
                pant2amount = b * 1600;
            }
            if (rpant3.isSelected() == true) {
                c = bpant3.getSelectedIndex() + 1;
                pant3amount = c * 1650;
            }

            totalAmount = pant1amount +
                    pant2amount +
                    pant3amount;
            if (totalAmount != 0) {
                int x = JOptionPane.showConfirmDialog(null, "Your Bill = " + totalAmount + " tk. Confirm Order?", " Conformation of Oder", 0);
                if (x == 0) {
                    setVisible(false);
                    new Payment(totalAmount, "Pant", f);

                    try {
                        File newfile = new File("data\\Last.txt");
                        newfile.createNewFile();
                        FileWriter file = new FileWriter("data\\Last.txt");

                        file.write("pant1--- " + a + " Piece----" + pant1amount + " tk."
                                + "\npant2----" + b + " Piece---" + pant2amount + " tk."
                                + "\npant3---" + c + " Piece---" + pant3amount + " tk."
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