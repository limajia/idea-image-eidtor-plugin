package com.imageEditor.ui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

public class Base64Dialog extends JDialog {
    
    private final BufferedImage image;
    private JTextArea textArea;
    
    public Base64Dialog(Component parent, BufferedImage image) {
        super((Frame) SwingUtilities.getWindowAncestor(parent), "Base64 Converter", true);
        this.image = image;
        
        initComponents();
        generateBase64();
        
        setSize(600, 400);
        setLocationRelativeTo(parent);
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Base64 encoded image:"));
        add(topPanel, BorderLayout.NORTH);
        
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton copyBtn = new JButton("Copy to Clipboard");
        copyBtn.addActionListener(e -> copyToClipboard());
        
        JButton copyHtmlBtn = new JButton("Copy as HTML");
        copyHtmlBtn.addActionListener(e -> copyAsHtml());
        
        JButton copyCssBtn = new JButton("Copy as CSS");
        copyCssBtn.addActionListener(e -> copyAsCss());
        
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        
        buttonPanel.add(copyBtn);
        buttonPanel.add(copyHtmlBtn);
        buttonPanel.add(copyCssBtn);
        buttonPanel.add(closeBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void generateBase64() {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            byte[] imageBytes = baos.toByteArray();
            String base64 = Base64.getEncoder().encodeToString(imageBytes);
            textArea.setText(base64);
        } catch (IOException e) {
            textArea.setText("Error generating Base64: " + e.getMessage());
        }
    }
    
    private void copyToClipboard() {
        Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(textArea.getText()), null);
        JOptionPane.showMessageDialog(this, "Copied to clipboard!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void copyAsHtml() {
        String html = "<img src=\"data:image/png;base64," + textArea.getText() + "\" />";
        Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(html), null);
        JOptionPane.showMessageDialog(this, "HTML code copied to clipboard!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void copyAsCss() {
        String css = "background-image: url(data:image/png;base64," + textArea.getText() + ");";
        Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new StringSelection(css), null);
        JOptionPane.showMessageDialog(this, "CSS code copied to clipboard!",
                "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}
