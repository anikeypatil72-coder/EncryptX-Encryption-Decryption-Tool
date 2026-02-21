package main.java;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class UiKit {
    public static final Color BG_TOP=new Color(6,16,40);
    public static final Color BG_BOTTOM=new Color(8,34,86);
    public static final Color CARD_BG=new Color(10,22,48);
    public static final Color PANEL_BG=new Color(12,28,60);
    public static final Color BORDER=new Color(0,140,200);
    public static final Color ACCENT=new Color(0,188,255);
    public static final Color TEXT_PRIMARY=new Color(230,242,255);
    public static final Color TEXT_MUTED=new Color(140,170,200);

    public static final Font FONT_BRAND=new Font("Segoe UI",Font.BOLD,20);
    public static final Font FONT_TITLE=new Font("Segoe UI",Font.BOLD,28);
    public static final Font FONT_SUBTITLE=new Font("Segoe UI",Font.PLAIN,16);
    public static final Font FONT_BODY=new Font("Segoe UI",Font.PLAIN,14);
    public static final Font FONT_BUTTON=new Font("Segoe UI",Font.BOLD,14);

    private UiKit(){
    }

    public static GradientPanel createRootPanel(){
        return new GradientPanel(BG_TOP,BG_BOTTOM);
    }

    public static RoundedPanel createCardPanel(){
        RoundedPanel p=new RoundedPanel(24,CARD_BG,BORDER);
        p.setLayout(new BorderLayout());
        return p;
    }

    public static RoundedPanel createInnerCard(){
        RoundedPanel p=new RoundedPanel(16,PANEL_BG,BORDER);
        p.setLayout(new BorderLayout());
        return p;
    }

    public static JLabel createTitle(String text){
        JLabel l=new JLabel(text);
        l.setFont(FONT_TITLE);
        l.setForeground(TEXT_PRIMARY);
        return l;
    }

    public static JLabel createLabel(String text){
        JLabel l=new JLabel(text);
        l.setFont(FONT_BODY);
        l.setForeground(TEXT_MUTED);
        return l;
    }

    public static JLabel createBrandLabel(){
        JLabel l=new JLabel("EncryptX");
        l.setFont(FONT_BRAND);
        l.setForeground(TEXT_PRIMARY);
        return l;
    }

    public static JLabel createToolLabel(){
        JLabel l=new JLabel("Encryption/Decryption Tool");
        l.setFont(FONT_BODY);
        l.setForeground(ACCENT);
        return l;
    }

    public static void styleTextField(JTextField field){
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT);
        field.setBackground(PANEL_BG);
        field.setBorder(new CompoundBorder(new LineBorder(BORDER,1,true),new EmptyBorder(8,12,8,12)));
    }

    public static void stylePasswordField(JPasswordField field){
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT);
        field.setBackground(PANEL_BG);
        field.setBorder(new CompoundBorder(new LineBorder(BORDER,1,true),new EmptyBorder(8,12,8,12)));
    }

    public static JButton createPrimaryButton(String text){
        JButton b=new JButton(text);
        b.setFont(FONT_BUTTON);
        b.setForeground(new Color(6,16,40));
        b.setBackground(ACCENT);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10,18,10,18));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton createSecondaryButton(String text){
        JButton b=new JButton(text);
        b.setFont(FONT_BUTTON);
        b.setForeground(TEXT_PRIMARY);
        b.setBackground(PANEL_BG);
        b.setFocusPainted(false);
        b.setBorder(new LineBorder(BORDER,1,true));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton createTabButton(String text, boolean active){
        JButton b=new JButton(text);
        b.setFont(FONT_BODY);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(6,16,6,16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if(active){
            b.setForeground(new Color(6,16,40));
            b.setBackground(ACCENT);
            b.setOpaque(true);
        }else{
            b.setForeground(TEXT_PRIMARY);
            b.setBackground(PANEL_BG);
            b.setOpaque(true);
            b.setBorder(new LineBorder(BORDER,1,true));
        }
        return b;
    }

    public static JButton createNavButton(String text, boolean active){
        JButton b=new JButton(text);
        b.setFont(FONT_BODY);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if(active){
            b.setOpaque(true);
            b.setBackground(new Color(0,60,110));
            b.setForeground(TEXT_PRIMARY);
            b.setBorder(new CompoundBorder(new LineBorder(BORDER,1,true),new EmptyBorder(10,12,10,12)));
        }else{
            b.setOpaque(false);
            b.setContentAreaFilled(false);
            b.setForeground(TEXT_MUTED);
            b.setBorder(new EmptyBorder(10,12,10,12));
        }
        return b;
    }

    public static JButton createCardButton(String title, String subtitle){
        String html="<html><div style='text-align:center;'><b>"+title+"</b><br/>"+subtitle+"</div></html>";
        JButton b=new JButton(html);
        b.setFont(FONT_BODY);
        b.setForeground(TEXT_PRIMARY);
        b.setBackground(new Color(10,30,60));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(new CompoundBorder(new LineBorder(BORDER,1,true),new EmptyBorder(16,16,16,16)));
        b.setPreferredSize(new Dimension(220,140));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton createLinkButton(String text){
        JButton b=new JButton(text);
        b.setFont(FONT_BODY);
        b.setForeground(ACCENT);
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setBorder(BorderFactory.createEmptyBorder(4,4,4,4));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setFocusPainted(false);
        return b;
    }

    public static class GradientPanel extends JPanel{
        private final Color top;
        private final Color bottom;

        public GradientPanel(Color top, Color bottom){
            this.top=top;
            this.bottom=bottom;
            setOpaque(true);
        }

        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D g2=(Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gp=new GradientPaint(0,0,top,0,getHeight(),bottom);
            g2.setPaint(gp);
            g2.fillRect(0,0,getWidth(),getHeight());
            g2.dispose();
        }
    }

    public static class RoundedPanel extends JPanel{
        private final int radius;
        private final Color background;
        private final Color border;

        public RoundedPanel(int radius, Color background, Color border){
            this.radius=radius;
            this.background=background;
            this.border=border;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D g2=(Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int w=getWidth();
            int h=getHeight();
            if(background!=null){
                g2.setColor(background);
                g2.fillRoundRect(0,0,w-1,h-1,radius,radius);
            }
            if(border!=null){
                g2.setColor(border);
                g2.drawRoundRect(0,0,w-1,h-1,radius,radius);
            }
            g2.dispose();
        }
    }

    public static class LockArtPanel extends JPanel{
        public LockArtPanel(){
            setOpaque(false);
            setPreferredSize(new Dimension(320,320));
        }

        @Override
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D g2=(Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);

            int size=Math.min(getWidth(),getHeight())-30;
            int x=(getWidth()-size)/2;
            int y=(getHeight()-size)/2;

            GradientPaint gp=new GradientPaint(x,y,new Color(0,120,200),x+size,y+size,new Color(0,40,90));
            g2.setPaint(gp);
            g2.fillOval(x,y,size,size);

            g2.setColor(new Color(0,190,255,120));
            g2.setStroke(new BasicStroke(2f));
            g2.drawOval(x+8,y+8,size-16,size-16);

            int lockW=size/3;
            int lockH=size/3;
            int lx=getWidth()/2-lockW/2;
            int ly=getHeight()/2-lockH/2;

            g2.setColor(new Color(220,245,255));
            g2.fillRoundRect(lx,ly,lockW,lockH,12,12);

            g2.setStroke(new BasicStroke(6f));
            int shW=lockW-10;
            int shH=lockH/2;
            g2.drawArc(lx+5,ly-shH/2,shW,shH,0,180);

            g2.setColor(new Color(0,70,130));
            g2.fillOval(lx+lockW/2-5,ly+lockH/2-6,10,10);
            g2.fillRect(lx+lockW/2-2,ly+lockH/2+2,4,lockH/3);

            g2.dispose();
        }
    }
}
