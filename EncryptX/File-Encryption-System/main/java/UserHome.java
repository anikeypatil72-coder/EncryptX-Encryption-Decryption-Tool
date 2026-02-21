package main.java;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class UserHome extends JFrame implements ActionListener{
    private int user_id;
    private JButton card_encrypt;
    private JButton card_decrypt;
    private JButton card_history;

    private JButton nav_home;
    private JButton nav_encrypt;
    private JButton nav_history;
    private JButton nav_settings;
    private JButton nav_logout;

    UserHome(int user_id){
        this.user_id=user_id;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Encryption/Decryption Tool");
        setSize(1200,720);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root=UiKit.createRootPanel();
        root.setLayout(new GridBagLayout());
        setContentPane(root);

        UiKit.RoundedPanel card=UiKit.createCardPanel();
        card.setPreferredSize(new Dimension(1100,640));
        root.add(card,new GridBagConstraints());

        JPanel header=new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(16,24,0,24));
        header.add(UiKit.createBrandLabel(),BorderLayout.WEST);
        header.add(UiKit.createToolLabel(),BorderLayout.EAST);
        card.add(header,BorderLayout.NORTH);

        JPanel nav=buildNav();
        card.add(nav,BorderLayout.WEST);

        JPanel content=new JPanel(new BorderLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(24,24,24,24));
        card.add(content,BorderLayout.CENTER);

        JLabel title=UiKit.createTitle("Welcome to Encryption/Decryption Tool");
        content.add(title,BorderLayout.NORTH);

        JPanel cards=new JPanel(new GridLayout(1,3,16,16));
        cards.setOpaque(false);
        cards.setBorder(new EmptyBorder(24,0,24,0));
        card_encrypt=UiKit.createCardButton("Encrypt","Secure your data");
        card_decrypt=UiKit.createCardButton("Decrypt","Unlock your data");
        card_history=UiKit.createCardButton("View History","Past operations");
        card_encrypt.addActionListener(this);
        card_decrypt.addActionListener(this);
        card_history.addActionListener(this);
        cards.add(card_encrypt);
        cards.add(card_decrypt);
        cards.add(card_history);
        content.add(cards,BorderLayout.CENTER);

        JPanel footer=new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0));
        footer.setOpaque(false);
        footer.add(new UiKit.LockArtPanel());
        content.add(footer,BorderLayout.SOUTH);
    }

    private JPanel buildNav(){
        JPanel nav=new JPanel();
        nav.setOpaque(false);
        nav.setPreferredSize(new Dimension(200,0));
        nav.setLayout(new BoxLayout(nav,BoxLayout.Y_AXIS));
        nav.setBorder(new EmptyBorder(16,16,16,16));

        nav_home=UiKit.createNavButton("Home",true);
        nav_encrypt=UiKit.createNavButton("Encrypt & Decrypt",false);
        nav_history=UiKit.createNavButton("History",false);
        nav_settings=UiKit.createNavButton("Settings",false);
        nav_logout=UiKit.createNavButton("Logout",false);

        nav_home.addActionListener(this);
        nav_encrypt.addActionListener(this);
        nav_history.addActionListener(this);
        nav_settings.addActionListener(this);
        nav_logout.addActionListener(this);

        nav.add(nav_home);
        nav.add(Box.createVerticalStrut(4));
        nav.add(nav_encrypt);
        nav.add(Box.createVerticalStrut(4));
        nav.add(nav_history);
        nav.add(Box.createVerticalStrut(4));
        nav.add(nav_settings);
        nav.add(Box.createVerticalStrut(4));
        nav.add(nav_logout);

        return nav;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==card_encrypt || e.getSource()==nav_encrypt){
            Encrypt uh=new Encrypt(user_id);
            uh.setTitle("Encryption/Decryption Tool");
            uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
            uh.setVisible(true);
            dispose();
            return;
        }
        if(e.getSource()==card_decrypt){
            Decrypt uh=new Decrypt(user_id);
            uh.setTitle("Encryption/Decryption Tool");
            uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
            uh.setVisible(true);
            dispose();
            return;
        }
        if(e.getSource()==card_history || e.getSource()==nav_history){
            showHistoryDialog();
            return;
        }
        if(e.getSource()==nav_logout){
            Login uh=new Login();
            uh.setTitle("Encryption/Decryption Tool");
            uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
            uh.setVisible(true);
            dispose();
        }
    }

    private void showHistoryDialog(){
        JDialog dialog=new JDialog(this,"History",true);
        dialog.setSize(720,420);
        dialog.setLocationRelativeTo(this);

        DefaultTableModel model=new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"File ID","File Name","Remarks"});
        JTable table=new JTable(model);
        JScrollPane scroll=new JScrollPane(table);
        dialog.add(scroll,BorderLayout.CENTER);

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_enc_sys","root","apple");
            PreparedStatement st=conn.prepareStatement("select file_id,file_name,description from uploads where user_id=?");
            st.setInt(1,user_id);
            ResultSet rs=st.executeQuery();
            while(rs.next()){
                int fid=rs.getInt("file_id");
                String fname=rs.getString("file_name");
                String desc=rs.getString("description");
                model.addRow(new Object[]{fid,fname,desc});
            }
            conn.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }

        dialog.setVisible(true);
    }
}
