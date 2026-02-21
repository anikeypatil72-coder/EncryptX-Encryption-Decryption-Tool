package main.java;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Register extends JFrame implements ActionListener{
    private JTextField id;
    private JTextField name;
    private JPasswordField pwd;
    private JPasswordField pwdConfirm;
    private JButton but_reg;
    private JButton but_login;

    public static void main(String args[]){
        try{
            Register frame=new Register();
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frame.setVisible(true);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public Register(){
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Encryption/Decryption Tool");
        setSize(1100,650);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root=UiKit.createRootPanel();
        root.setLayout(new GridBagLayout());
        setContentPane(root);

        UiKit.RoundedPanel card=UiKit.createCardPanel();
        card.setPreferredSize(new Dimension(980,520));

        GridBagConstraints gbc=new GridBagConstraints();
        gbc.gridx=0;
        gbc.gridy=0;
        root.add(card,gbc);

        JPanel header=new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(16,24,0,24));
        header.add(UiKit.createBrandLabel(),BorderLayout.WEST);
        header.add(UiKit.createToolLabel(),BorderLayout.EAST);
        card.add(header,BorderLayout.NORTH);

        JPanel body=new JPanel(new GridBagLayout());
        body.setOpaque(false);
        body.setBorder(new EmptyBorder(10,24,24,24));
        card.add(body,BorderLayout.CENTER);

        JPanel form=new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form,BoxLayout.Y_AXIS));

        JLabel title=UiKit.createTitle("Create Your Account");
        form.add(title);
        form.add(Box.createVerticalStrut(18));

        form.add(UiKit.createLabel("User ID"));
        id=new JTextField();
        UiKit.styleTextField(id);
        form.add(id);
        form.add(Box.createVerticalStrut(10));

        form.add(UiKit.createLabel("Name or Email"));
        name=new JTextField();
        UiKit.styleTextField(name);
        form.add(name);
        form.add(Box.createVerticalStrut(10));

        form.add(UiKit.createLabel("Password"));
        pwd=new JPasswordField();
        UiKit.stylePasswordField(pwd);
        form.add(pwd);
        form.add(Box.createVerticalStrut(10));

        form.add(UiKit.createLabel("Confirm Password"));
        pwdConfirm=new JPasswordField();
        UiKit.stylePasswordField(pwdConfirm);
        form.add(pwdConfirm);
        form.add(Box.createVerticalStrut(14));

        but_reg=UiKit.createPrimaryButton("Register");
        but_reg.addActionListener(this);
        form.add(but_reg);
        form.add(Box.createVerticalStrut(10));

        JPanel loginRow=new JPanel(new FlowLayout(FlowLayout.LEFT,6,0));
        loginRow.setOpaque(false);
        JLabel loginMsg=UiKit.createLabel("Already have an account?");
        but_login=UiKit.createLinkButton("Login");
        but_login.addActionListener(this);
        loginRow.add(loginMsg);
        loginRow.add(but_login);
        form.add(loginRow);

        GridBagConstraints left=new GridBagConstraints();
        left.gridx=0;
        left.gridy=0;
        left.weightx=0.55;
        left.weighty=1.0;
        left.anchor=GridBagConstraints.NORTHWEST;
        left.fill=GridBagConstraints.BOTH;
        left.insets=new Insets(0,0,0,20);
        body.add(form,left);

        UiKit.LockArtPanel hero=new UiKit.LockArtPanel();
        GridBagConstraints right=new GridBagConstraints();
        right.gridx=1;
        right.gridy=0;
        right.weightx=0.45;
        right.weighty=1.0;
        right.fill=GridBagConstraints.BOTH;
        right.insets=new Insets(0,20,0,0);
        body.add(hero,right);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==but_login){
            Login uh=new Login();
            uh.setTitle("Encryption/Decryption Tool");
            uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
            uh.setVisible(true);
            dispose();
            return;
        }

        if(e.getSource()==but_reg){
            String raw_id=id.getText().trim();
            String input_name=name.getText().trim();
            String input_pwd=new String(pwd.getPassword());
            String input_confirm=new String(pwdConfirm.getPassword());
            if(raw_id.isEmpty() || input_name.isEmpty() || input_pwd.isEmpty() || input_confirm.isEmpty()){
                JOptionPane.showMessageDialog(but_reg,"Enter all values to proceed.");
                return;
            }
            if(!input_pwd.equals(input_confirm)){
                JOptionPane.showMessageDialog(but_reg,"Passwords do not match.");
                return;
            }

            int input_id;
            try{
                input_id=Integer.parseInt(raw_id);
            }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(but_reg,"User ID must be a number.");
                return;
            }

            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_enc_sys","root","apple");
                PreparedStatement st=conn.prepareStatement("select user_id,name,password from user_data where user_id=?;");
                st.setInt(1,input_id);

                ResultSet rs=st.executeQuery();
                if(rs.next()){
                    JOptionPane.showMessageDialog(but_reg,"Given user_id already exists!");
                }else{
                    PreparedStatement sq=conn.prepareStatement("INSERT into user_data values (?,?,?)");
                    sq.setInt(1, input_id);
                    sq.setString(2, input_name);
                    sq.setString(3, input_pwd);

                    int r=sq.executeUpdate();

                    if(r>0){
                        conn.close();

                        Login uh=new Login();
                        uh.setTitle("Encryption/Decryption Tool");
                        uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
                        uh.setVisible(true);
                        dispose();
                    }
                }
            }
            catch (Exception sqlException){
                sqlException.printStackTrace();
                JOptionPane.showMessageDialog(but_reg,"Registration failed: "+sqlException.getMessage());
            }
        }
    }
}
