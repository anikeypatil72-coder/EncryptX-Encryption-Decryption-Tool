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
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;

public class Encrypt extends JFrame implements ActionListener{
    private int user_id;
    private String file_p;
    private JTextField file_path;
    private JTextField file_name;
    private JTextField file_key;
    private JTextField file_desc;
    private JButton but_enc;
    private JButton but_dec;
    private JButton but_open;

    private JButton nav_home;
    private JButton nav_encrypt;
    private JButton nav_history;
    private JButton nav_settings;
    private JButton nav_logout;

    private JButton tab_encrypt;
    private JButton tab_decrypt;

    Encrypt(int id){
        this.user_id=id;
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
        tab_encrypt=UiKit.createTabButton("Encrypt",true);
        tab_decrypt=UiKit.createTabButton("Decrypt",false);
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

        form.add(UiKit.createLabel("Select file"));
        file_path=new JTextField();
        file_path.setEditable(false);
        UiKit.styleTextField(file_path);
        but_open=UiKit.createSecondaryButton("Upload File");
        but_open.addActionListener(this);
        JPanel uploadRow=new JPanel(new BorderLayout(8,0));
        uploadRow.setOpaque(false);
        uploadRow.add(file_path,BorderLayout.CENTER);
        uploadRow.add(but_open,BorderLayout.EAST);
        form.add(Box.createVerticalStrut(6));
        form.add(uploadRow);
        form.add(Box.createVerticalStrut(12));

        form.add(UiKit.createLabel("File Name"));
        file_name=new JTextField();
        UiKit.styleTextField(file_name);
        form.add(file_name);
        form.add(Box.createVerticalStrut(10));

        form.add(UiKit.createLabel("Description"));
        file_desc=new JTextField();
        UiKit.styleTextField(file_desc);
        form.add(file_desc);
        form.add(Box.createVerticalStrut(10));

        form.add(UiKit.createLabel("Encryption Key"));
        file_key=new JTextField();
        UiKit.styleTextField(file_key);
        form.add(file_key);
        form.add(Box.createVerticalStrut(14));

        JPanel actions=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
        actions.setOpaque(false);
        but_enc=UiKit.createPrimaryButton("Encrypt");
        but_enc.addActionListener(this);
        but_dec=UiKit.createSecondaryButton("Decrypt");
        but_dec.addActionListener(this);
        actions.add(but_enc);
        actions.add(but_dec);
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
        if(e.getSource()==but_open){
            JFileChooser j=new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
            j.setAcceptAllFileFilterUsed(true);
            j.setDialogTitle("Select a file");

            int r=j.showOpenDialog(null);
            if(r==JFileChooser.APPROVE_OPTION){
                file_p=j.getSelectedFile().getAbsolutePath();
                file_path.setText(file_p);
                if(file_name.getText().trim().isEmpty()){
                    file_name.setText(j.getSelectedFile().getName());
                }
            }else{
                file_p=null;
                file_path.setText("Operation Cancelled");
            }
            return;
        }

        if(e.getSource()==but_dec || e.getSource()==tab_decrypt){
            openDecrypt();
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

        if(e.getSource()==but_enc){
            String ip_filedesc=file_desc.getText();
            String ip_filekey=file_key.getText();
            String ip_filename=file_name.getText();
            if(file_p==null || file_p.isEmpty() || ip_filedesc.isEmpty() || ip_filekey.isEmpty() || ip_filename.isEmpty()){
                JOptionPane.showMessageDialog(but_enc,"Empty fields not allowed.");
                return;
            }

            File input_file=new File(file_p);
            if(!input_file.isFile()){
                JOptionPane.showMessageDialog(but_enc,"Selected file does not exist.");
                return;
            }
            if(!isValidKeyLength(ip_filekey)){
                JOptionPane.showMessageDialog(but_enc,"Key must be at least 2 characters.");
                return;
            }

            File out_dir=getDownloadDir();
            String out_name=ip_filename.endsWith(".encrypted") ? ip_filename : ip_filename+".encrypted";
            File enc_file=new File(out_dir,out_name);

            try{
                Algo.encrypt(ip_filekey,input_file,enc_file);

                try{
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/file_enc_sys","root","apple");
                    String querySetLimit="SET GLOBAL max_allowed_packet=104857600";
                    Statement stlimit=conn.createStatement();
                    stlimit.execute(querySetLimit);

                    PreparedStatement sql=conn.prepareStatement("insert into uploads(user_id,data,file_key,file_name,description) values (?,?,?,?,?); ");
                    InputStream inputStream=new FileInputStream(enc_file);

                    sql.setInt(1,user_id);
                    sql.setBlob(2,inputStream);
                    sql.setString(3,ip_filekey);
                    sql.setString(4,ip_filename);
                    sql.setString(5,ip_filedesc);

                    int row=sql.executeUpdate();
                    if(row>0){
                        JOptionPane.showMessageDialog(null,"File successfully encrypted and saved in downloads");
                    }

                    conn.close();
                    inputStream.close();

                    UserHome uh=new UserHome(user_id);
                    uh.setTitle("Encryption/Decryption Tool");
                    uh.setExtendedState(JFrame.MAXIMIZED_BOTH);
                    uh.setVisible(true);
                    dispose();
                }catch(Exception exsql){
                    exsql.printStackTrace();
                    JOptionPane.showMessageDialog(but_enc,"Database error: "+exsql.getMessage());
                }

            }catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(but_enc,"Encryption failed: "+ex.getMessage());
            }
        }
    }

    private void openDecrypt(){
        Decrypt uh=new Decrypt(user_id);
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
}
