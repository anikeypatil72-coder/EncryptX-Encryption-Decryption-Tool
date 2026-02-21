package main.java;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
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
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Decrypt extends JFrame implements ActionListener{
    private int user_id;
    private JTextField file_id;
    private JTextField file_name;
    private JTextField file_key;
    private JButton but_dec;
    private JButton but_enc;

    private JButton nav_home;
    private JButton nav_encrypt;
    private JButton nav_history;
    private JButton nav_settings;
    private JButton nav_logout;

    private JButton tab_encrypt;
    private JButton tab_decrypt;

    Decrypt(int user_id){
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
        content.setBorder(new EmptyBorder(16,24,24,24));
        card.add(content,BorderLayout.CENTER);

        JPanel top=new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top,BoxLayout.Y_AXIS));
        JLabel title=UiKit.createTitle("Encrypt & Decrypt Data");
        top.add(title);
        top.add(Box.createVerticalStrut(8));

        JPanel tabs=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        tabs.setOpaque(false);
        tab_encrypt=UiKit.createTabButton("Encrypt",false);
        tab_decrypt=UiKit.createTabButton("Decrypt",true);
        tab_encrypt.addActionListener(this);
        tab_decrypt.addActionListener(this);
        tabs.add(tab_encrypt);
        tabs.add(tab_decrypt);
        top.add(tabs);
        content.add(top,BorderLayout.NORTH);

        JPanel body=new JPanel(new GridBagLayout());
        body.setOpaque(false);
        content.add(body,BorderLayout.CENTER);

        UiKit.RoundedPanel form=UiKit.createInnerCard();
        form.setBorder(new EmptyBorder(18,18,18,18));
        form.setLayout(new BoxLayout(form,BoxLayout.Y_AXIS));

        form.add(UiKit.createLabel("File ID"));
        file_id=new JTextField();
        UiKit.styleTextField(file_id);
        form.add(file_id);
        form.add(Box.createVerticalStrut(10));

        form.add(UiKit.createLabel("File Name"));
        file_name=new JTextField();
        UiKit.styleTextField(file_name);
        form.add(file_name);
        form.add(Box.createVerticalStrut(10));

        form.add(UiKit.createLabel("File Key"));
        file_key=new JTextField();
        UiKit.styleTextField(file_key);
        form.add(file_key);
        form.add(Box.createVerticalStrut(14));

        JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        actions.setOpaque(false);
        but_dec=UiKit.createPrimaryButton("Decrypt");
        but_dec.addActionListener(this);
        but_enc=UiKit.createSecondaryButton("Encrypt");
        but_enc.addActionListener(this);
        actions.add(but_dec);
        actions.add(but_enc);
        form.add(actions);

        GridBagConstraints left=new GridBagConstraints();
        left.gridx=0;
        left.gridy=0;
        left.weightx=0.6;
        left.weighty=1.0;
        left.fill=GridBagConstraints.BOTH;
        left.insets=new Insets(0,0,0,20);
        body.add(form,left);

        UiKit.LockArtPanel hero=new UiKit.LockArtPanel();
        GridBagConstraints right=new GridBagConstraints();
        right.gridx=1;
        right.gridy=0;
        right.weightx=0.4;
        right.weighty=1.0;
        right.fill=GridBagConstraints.BOTH;
        right.insets=new Insets(0,20,0,0);
        body.add(hero,right);
    }

    private JPanel buildNav(){
        JPanel nav=new JPanel();
        nav.setOpaque(false);
        nav.setPreferredSize(new Dimension(200,0));
        nav.setLayout(new BoxLayout(nav,BoxLayout.Y_AXIS));
        nav.setBorder(new EmptyBorder(16,16,16,16));

        nav_home=UiKit.createNavButton("Home",false);
        nav_encrypt=UiKit.createNavButton("Encrypt & Decrypt",true);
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
        if(e.getSource()==but_enc || e.getSource()==tab_encrypt){
            openEncrypt();
            return;
        }

        if(e.getSource()==nav_home){
            UserHome uh=new UserHome(user_id);
            uh.setTitle("Encryption/Decryption Tool");
            uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
            uh.setVisible(true);
            dispose();
            return;
        }
        if(e.getSource()==nav_history){
            JOptionPane.showMessageDialog(this,"Open Home and click View History.");
            return;
        }
        if(e.getSource()==nav_settings){
            JOptionPane.showMessageDialog(this,"Settings are not implemented.");
            return;
        }

        if(e.getSource()==nav_logout){
            Login uh=new Login();
            uh.setTitle("Encryption/Decryption Tool");
            uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
            uh.setVisible(true);
            dispose();
            return;
        }

        if(e.getSource()==but_dec){
            String raw_id=file_id.getText().trim();
            String ip_file_key=file_key.getText();
            String ip_file_name=file_name.getText();
            if(raw_id.isEmpty() || ip_file_key.isEmpty() || ip_file_name.isEmpty()){
                JOptionPane.showMessageDialog(but_dec,"Empty fields not allowed.");
                return;
            }
            int ip_file_id;
            try{
                ip_file_id=Integer.parseInt(raw_id);
            }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(but_dec,"File ID must be a number.");
                return;
            }
            if(!isValidKeyLength(ip_file_key)){
                JOptionPane.showMessageDialog(but_dec,"Key must be at least 2 characters.");
                return;
            }

            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_enc_sys","root","apple");
                PreparedStatement check=conn.prepareStatement("select user_id from uploads where file_id=?");
                check.setInt(1, ip_file_id);
                ResultSet r=check.executeQuery();
                if(!r.next()){
                    JOptionPane.showMessageDialog(null,"File not found for given ID.");
                    conn.close();
                    return;
                }
                int uid=r.getInt("user_id");
                if(uid!=user_id){
                    JOptionPane.showMessageDialog(null,"Invalid user id for given file id.");
                    conn.close();
                    return;
                }

                PreparedStatement sql=conn.prepareStatement("select * from uploads where file_id=?");
                sql.setInt(1, ip_file_id);
                ResultSet rs=sql.executeQuery();

                if(!rs.next()){
                    JOptionPane.showMessageDialog(null,"File not found for given ID.");
                    conn.close();
                    return;
                }

                String db_file_key=rs.getString("file_key");
                String stored_name=rs.getString("file_name");
                if(!stored_name.equals(ip_file_name)){
                    JOptionPane.showMessageDialog(null,"File name does not match.");
                    conn.close();
                    return;
                }
                if(db_file_key.equals(ip_file_key)){
                    Blob data=rs.getBlob("data");
                    File enc_file=new File(System.getProperty("java.io.tmpdir"),"temp.encrypted");
                    InputStream inputStream=data.getBinaryStream();
                    OutputStream outputStream=new FileOutputStream(enc_file.getAbsolutePath());

                    int bytesread=-1;
                    byte[] buffer=new byte[(int) data.length()];
                    while((bytesread=inputStream.read(buffer))!=-1){
                        outputStream.write(buffer,0,bytesread);
                    }

                    inputStream.close();
                    outputStream.close();

                    File out_dir=getDownloadDir();
                    File dec_file=buildDecryptedOutput(out_dir,stored_name,ip_file_id);
                    try{
                        Algo.decrypt(db_file_key,enc_file,dec_file);
                        JOptionPane.showMessageDialog(null,"Decryption successful, file saved in downloads as "+dec_file.getName());
                        dispose();
                        UserHome uh=new UserHome(user_id);
                        uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
                        uh.setTitle("Encryption/Decryption Tool");
                        uh.setVisible(true);
                    }catch(Exception ex){
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null,"Decryption failed: "+ex.getMessage());
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"The file keys don't match");
                }
                conn.close();

            }catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,"Database error: "+ex.getMessage());
            }
        }
    }

    private void openEncrypt(){
        Encrypt uh=new Encrypt(user_id);
        uh.setTitle("Encryption/Decryption Tool");
        uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
        uh.setVisible(true);
        dispose();
    }

    private File getDownloadDir(){
        File home=new File(System.getProperty("user.home"));
        File downloads=new File(home,"Downloads");
        return downloads.isDirectory() ? downloads : home;
    }

    private boolean isValidKeyLength(String key){
        int len=key.getBytes(StandardCharsets.UTF_8).length;
        return len>=2;
    }

    private File buildDecryptedOutput(File outDir, String storedName, int fileId){
        String safeName;
        if(storedName==null || storedName.trim().isEmpty()){
            safeName=fileId+".decrypted";
        }else{
            safeName=new File(storedName).getName();
        }

        File candidate=new File(outDir,safeName);
        if(!candidate.exists()){
            return candidate;
        }

        String base=safeName;
        String ext="";
        int dot=safeName.lastIndexOf('.');
        if(dot>0 && dot<safeName.length()-1){
            base=safeName.substring(0,dot);
            ext=safeName.substring(dot);
        }

        int i=1;
        while(true){
            File next=new File(outDir,base+" ("+i+")"+ext);
            if(!next.exists()){
                return next;
            }
            i++;
        }
    }
}
