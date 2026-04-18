package classes;


import java.awt.*;


import javax.swing.*;


import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


public class Shirt extends JFrame implements ActionListener {



    private Container c;
    private JButton shirt1;
    private JButton shirt2;
    private JButton shirt3;
    private JButton back;

    private JButton order;
	private JLabel title2;
    private JLabel nmshirt1;
    private JLabel prshirt1;
    private JLabel nmshirt2;
    private JLabel prshirt2;
    private JLabel nmshirt3;

    private JLabel prshirt3;

    //private JLabel banner;
    private JButton crice;

    private JButton cshirt2;

    private JButton cshirt3;

    private JCheckBox rshirt1;

    private JCheckBox rshirt2;

    private JCheckBox rshirt3;

    private JComboBox<String> bshirt1;

    private JComboBox<String> bshirt2;

    private JComboBox<String> bshirt3;

    private String a []= {"1","2","3","4","5","6","7","8","9","10"};

    private String b []= {"1","2","3","4","5","6","7","8","9","10"};

    private String d []= {"1","2","3","4","5","6","7","8","9","10"};


    private String f;

    public Shirt(String user){

        ImageIcon framelogo     = new ImageIcon("icons/logo.png");
        setIconImage(framelogo.getImage());

        f=user;


        Icon bicon = new ImageIcon("icons/banner2.png");
        Icon ricei = new ImageIcon("icons/shirt1.png");
        Icon shirt2i = new ImageIcon("icons/shirt2.png");
        Icon shirt3i = new ImageIcon("icons/shirt3.png");





        setTitle("Shirt");
        setBounds(0,0,900,600);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);



        c = getContentPane();
        c.setLayout(null);
		c.setBackground(new Color(153, 153, 153));


        back = new JButton("Back");
        back.setBounds(145,500, 150, 50);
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
		
		title2 = new JLabel("EID-AL-ADHA SHIRTS COLLECTION ");
        title2.setBounds(200, 5, 500, 50);
        title2.setFont(new Font("Arial Black", Font.PLAIN, 25));
        c.add(title2);





        shirt1 = new JButton(ricei);
        shirt1.setBounds(120,175,200,200);
        shirt1.addActionListener(this);
        c.add(shirt1);


        rshirt1 = new JCheckBox("Shirt-1");
        rshirt1.setBounds(120,385, 200, 30);
        rshirt1.setFont(new Font("Areal",Font.PLAIN,15));
        c.add(rshirt1);



        prshirt1 = new JLabel("1200 Tk");
        prshirt1.setBounds(150,415,150,20);
        prshirt1.setFont(new Font("Areal",Font.PLAIN,15));
        c.add(prshirt1);





        bshirt1 = new JComboBox<String>(a);
        bshirt1.setBounds(120,445,70,20);
        c.add(bshirt1);



        nmshirt1 =new JLabel("Peice");
        nmshirt1.setBounds(200,445,50,20);
        nmshirt1.setFont(new Font("Areal",Font.PLAIN,15));
        c.add(nmshirt1);

        shirt2 = new JButton(shirt2i);

        shirt2.setBounds(350, 75, 200, 200);

        shirt2.addActionListener(this);

        c.add(shirt2);


        rshirt2 = new JCheckBox("Shirt-2");

        rshirt2.setBounds(360, 310, 200, 30);

        rshirt2.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(rshirt2);


        prshirt2 = new JLabel("1850 Tk");

        prshirt2.setBounds(390, 340, 150, 20);

        prshirt2.setFont(new Font("Areal", Font.PLAIN, 15));

        c.add(prshirt2);


         bshirt2 = new JComboBox<String>(b);

        bshirt2.setBounds(360, 370, 70, 20);

        c.add(bshirt2);


        nmshirt2 = new JLabel("piece");
        nmshirt2.setBounds(430, 370, 50, 20);
        nmshirt2.setFont(new Font("Areal", Font.PLAIN, 15));
        c.add(nmshirt2); 










       



        

        shirt3 = new JButton(shirt3i);
        shirt3.setBounds(600,175,200,200);
        shirt3.addActionListener(this);
        c.add(shirt3);



        rshirt3 = new JCheckBox("Shirt-3");
        rshirt3.setBounds(600,385, 200, 30);
        rshirt3.setFont(new Font("Areal",Font.PLAIN,15));
        c.add(rshirt3);



        prshirt3 = new JLabel("1550 Tk");
        prshirt3.setBounds(630,415,150,20);
        prshirt3.setFont(new Font("Areal",Font.PLAIN,15));
        c.add(prshirt3);



        bshirt3 = new JComboBox<String>(b);
        bshirt3.setBounds(600,445,70,20);
        c.add(bshirt3);



        nmshirt3 =new JLabel("Peice");
        nmshirt3.setBounds(680,445,150,20);
        nmshirt3.setFont(new Font("Areal",Font.PLAIN,15));
        c.add(nmshirt3);




        setVisible(true);


    }


    @Override

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()== back){

            new Clothing(f);

            setVisible(false);

        }
        else if (e.getSource() == order) {
            double totalAmount = 0;
            double shirt1amount = 0;
            double shirt2amount = 0;
            double shirt3amount = 0;
            int a = 0;
            int b = 0;
            int c = 0;


            if (rshirt1.isSelected() == true) {
                a = (bshirt1.getSelectedIndex()) + 1;
                shirt1amount = a * 1200;
            }
            if (rshirt2.isSelected() == true) {
                b = bshirt2.getSelectedIndex() + 1;
                shirt2amount = b * 1500;
            }
            if (rshirt3.isSelected() == true) {
                c = bshirt3.getSelectedIndex() + 1;
                shirt3amount = c * 1550;
            }

            totalAmount = shirt1amount +
                    shirt2amount +
                    shirt3amount;
            if (totalAmount != 0) {
                int x = JOptionPane.showConfirmDialog(null, "Your Bill = " + totalAmount + " tk. Confirm Order?", " Conformation of Oder", 0);
                if (x == 0) {
                    setVisible(false);
                    new Payment(totalAmount, "Shirt", f);

                    try {
                        File newfile = new File("data\\Last.txt");
                        newfile.createNewFile();
                        FileWriter file = new FileWriter("data\\Last.txt");

                        file.write("shirt1--- " + a + " Piece----" + shirt1amount + " tk."
                                + "\n shirt2----" + b + " Piece---" + shirt2amount + " tk."
                                + "\n shirt3---" + c + " Piece---" + shirt3amount + " tk."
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