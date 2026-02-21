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

public class Login extends JFrame implements ActionListener{
    private JTextField id;
    private JTextField name;
    private JPasswordField pwd;
    private JButton but_login;
    private JButton but_register;
    private JButton but_forgot;

    public Login(){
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

        JLabel title=UiKit.createTitle("Login to Your Account");
        form.add(title);
        form.add(Box.createVerticalStrut(18));

        form.add(UiKit.createLabel("User ID"));
        id=new JTextField();
        UiKit.styleTextField(id);
        form.add(id);
        form.add(Box.createVerticalStrut(12));

        form.add(UiKit.createLabel("Name"));
        name=new JTextField();
        UiKit.styleTextField(name);
        form.add(name);
        form.add(Box.createVerticalStrut(12));

        form.add(UiKit.createLabel("Password"));
        pwd=new JPasswordField();
        UiKit.stylePasswordField(pwd);
        form.add(pwd);
        form.add(Box.createVerticalStrut(16));

        but_login=UiKit.createPrimaryButton("Login");
        but_login.addActionListener(this);
        form.add(but_login);
        form.add(Box.createVerticalStrut(8));

        but_forgot=UiKit.createLinkButton("Forgot Password?");
        but_forgot.addActionListener(this);
        form.add(but_forgot);
        form.add(Box.createVerticalStrut(8));

        JPanel registerRow=new JPanel(new FlowLayout(FlowLayout.LEFT,6,0));
        registerRow.setOpaque(false);
        JLabel registerMsg=UiKit.createLabel("Don't have an account?");
        but_register=UiKit.createLinkButton("Register");
        but_register.addActionListener(this);
        registerRow.add(registerMsg);
        registerRow.add(but_register);
        form.add(registerRow);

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
        if(e.getSource()==but_register){
            Register reg=new Register();
            reg.setTitle("Encryption/Decryption Tool");
            reg.setExtendedState(JFrame.MAXIMIZED_BOTH);
            reg.setVisible(true);
            dispose();
            return;
        }
        if(e.getSource()==but_forgot){
            JOptionPane.showMessageDialog(but_forgot,"Password reset is not implemented.");
            return;
        }
        if(e.getSource()==but_login){
            String raw_id=id.getText().trim();
            String input_name=name.getText().trim();
            String input_pwd=new String(pwd.getPassword());

            if(raw_id.isEmpty() || input_name.isEmpty() || input_pwd.isEmpty()){
                JOptionPane.showMessageDialog(but_login,"Enter all values to proceed.");
                return;
            }

            int input_id;
            try{
                input_id=Integer.parseInt(raw_id);
            }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(but_login,"User ID must be a number.");
                return;
            }

            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_enc_sys","root","apple");
                PreparedStatement st=conn.prepareStatement("select user_id,name,password from user_data where user_id=? and name=? and password=?;");
                st.setInt(1,input_id);
                st.setString(2,input_name);
                st.setString(3,input_pwd);

                ResultSet rs=st.executeQuery();
                if(rs.next()){
                    conn.close();

                    UserHome uh=new UserHome(input_id);
                    uh.setTitle("Encryption/Decryption Tool");
                    uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
                    uh.setVisible(true);
                    dispose();
                }else{
                    JOptionPane.showMessageDialog(but_login,"Wrong user id & Password!");
                }
            }
            catch (Exception sqlException){
                sqlException.printStackTrace();
                JOptionPane.showMessageDialog(but_login,"Login failed: "+sqlException.getMessage());
            }
        }
    }
}
