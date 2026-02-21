package main.java;

import java.awt.Desktop;
import java.io.File;
import java.nio.charset.StandardCharsets;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.SwingUtilities;

public class OpenEncrypted {

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> run(args));
    }

    private static void run(String[] args){
        File encFile=null;
        if(args!=null && args.length>0){
            encFile=new File(args[0]);
            if(!encFile.isFile()){
                JOptionPane.showMessageDialog(null,"File not found: "+encFile.getAbsolutePath());
                encFile=null;
            }
        }

        if(encFile==null){
            JFileChooser chooser=new JFileChooser();
            chooser.setDialogTitle("Select encrypted file");
            int r=chooser.showOpenDialog(null);
            if(r!=JFileChooser.APPROVE_OPTION){
                return;
            }
            encFile=chooser.getSelectedFile();
            if(encFile==null || !encFile.isFile()){
                JOptionPane.showMessageDialog(null,"Selected file is not valid.");
                return;
            }
        }

        String key=promptForKey();
        if(key==null){
            return;
        }
        if(!isValidKeyLength(key)){
            JOptionPane.showMessageDialog(null,"Key must be at least 2 characters.");
            return;
        }

        File outFile=buildOutputFile(encFile);
        try{
            Algo.decrypt(key,encFile,outFile);
        }catch(Exception ex){
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null,"Decryption failed: "+ex.getMessage());
            return;
        }

        if(Desktop.isDesktopSupported()){
            try{
                Desktop.getDesktop().open(outFile);
            }catch(Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,"Decrypted file saved at: "+outFile.getAbsolutePath());
            }
        }else{
            JOptionPane.showMessageDialog(null,"Decrypted file saved at: "+outFile.getAbsolutePath());
        }
    }

    private static String promptForKey(){
        JPasswordField pwd=new JPasswordField();
        int result=JOptionPane.showConfirmDialog(null,pwd,"Enter file key",JOptionPane.OK_CANCEL_OPTION);
        if(result!=JOptionPane.OK_OPTION){
            return null;
        }
        return new String(pwd.getPassword());
    }

    private static boolean isValidKeyLength(String key){
        int len=key.getBytes(StandardCharsets.UTF_8).length;
        return len>=2;
    }

    private static File buildOutputFile(File encFile){
        File outDir=encFile.getParentFile();
        if(outDir==null){
            outDir=new File(System.getProperty("user.home"));
        }

        String name=encFile.getName();
        String base=name;
        String encryptedExt=".encrypted";
        if(name.toLowerCase().endsWith(encryptedExt)){
            base=name.substring(0,name.length()-encryptedExt.length());
        }
        if(base.isEmpty()){
            base="decrypted";
        }

        String ext="";
        int dot=base.lastIndexOf('.');
        if(dot>0 && dot<base.length()-1){
            ext=base.substring(dot);
            base=base.substring(0,dot);
        }

        File candidate=new File(outDir,base+ext);
        if(!candidate.exists()){
            return candidate;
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
