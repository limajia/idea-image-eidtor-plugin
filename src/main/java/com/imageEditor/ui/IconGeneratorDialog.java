package com.imageEditor.ui;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.DialogWrapper;
import org.jetbrains.annotations.Nullable;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class IconGeneratorDialog extends JDialog {
    
    private final BufferedImage sourceImage;
    private final Project project;
    private JComboBox<String> platformCombo;
    private JTextField outputDirField;
    
    private static final Map<String, int[]> ANDROID_SIZES = new HashMap<>();
    private static final Map<String, int[]> IOS_SIZES = new HashMap<>();
    
    static {
        ANDROID_SIZES.put("mdpi", new int[]{48, 48});
        ANDROID_SIZES.put("hdpi", new int[]{72, 72});
        ANDROID_SIZES.put("xhdpi", new int[]{96, 96});
        ANDROID_SIZES.put("xxhdpi", new int[]{144, 144});
        ANDROID_SIZES.put("xxxhdpi", new int[]{192, 192});
        
        IOS_SIZES.put("Icon-20@2x", new int[]{40, 40});
        IOS_SIZES.put("Icon-20@3x", new int[]{60, 60});
        IOS_SIZES.put("Icon-29@2x", new int[]{58, 58});
        IOS_SIZES.put("Icon-29@3x", new int[]{87, 87});
        IOS_SIZES.put("Icon-40@2x", new int[]{80, 80});
        IOS_SIZES.put("Icon-40@3x", new int[]{120, 120});
        IOS_SIZES.put("Icon-60@2x", new int[]{120, 120});
        IOS_SIZES.put("Icon-60@3x", new int[]{180, 180});
        IOS_SIZES.put("Icon-1024", new int[]{1024, 1024});
    }
    
    public IconGeneratorDialog(Component parent, BufferedImage image, Project project) {
        super((Frame) SwingUtilities.getWindowAncestor(parent), "Generate App Icons", true);
        this.sourceImage = image;
        this.project = project;
        
        initComponents();
        pack();
        setLocationRelativeTo(parent);
    }
    
    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        
        formPanel.add(new JLabel("Platform:"));
        platformCombo = new JComboBox<>(new String[]{"Android", "iOS", "Both"});
        formPanel.add(platformCombo);
        
        formPanel.add(new JLabel("Output Directory:"));
        JPanel dirPanel = new JPanel(new BorderLayout(5, 0));
        outputDirField = new JTextField(project != null ? project.getBasePath() : "");
        JButton browseBtn = new JButton("Browse");
        browseBtn.addActionListener(e -> browseDirectory());
        dirPanel.add(outputDirField, BorderLayout.CENTER);
        dirPanel.add(browseBtn, BorderLayout.EAST);
        formPanel.add(dirPanel);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton generateBtn = new JButton("Generate");
        generateBtn.addActionListener(e -> generateIcons());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        buttonPanel.add(generateBtn);
        buttonPanel.add(cancelBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(panel);
    }
    
    private void browseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            outputDirField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }
    
    private void generateIcons() {
        String platform = (String) platformCombo.getSelectedItem();
        String outputDir = outputDirField.getText();
        
        if (outputDir.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select output directory",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int count = 0;
            
            if ("Android".equals(platform) || "Both".equals(platform)) {
                count += generateAndroidIcons(outputDir);
            }
            
            if ("iOS".equals(platform) || "Both".equals(platform)) {
                count += generateIOSIcons(outputDir);
            }
            
            JOptionPane.showMessageDialog(this, 
                    "Successfully generated " + count + " icons!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, 
                    "Failed to generate icons: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private int generateAndroidIcons(String baseDir) throws IOException {
        File androidDir = new File(baseDir, "android");
        int count = 0;
        
        for (Map.Entry<String, int[]> entry : ANDROID_SIZES.entrySet()) {
            File dir = new File(androidDir, "mipmap-" + entry.getKey());
            dir.mkdirs();
            
            BufferedImage resized = resizeImage(sourceImage, entry.getValue()[0], entry.getValue()[1]);
            File output = new File(dir, "ic_launcher.png");
            ImageIO.write(resized, "png", output);
            count++;
        }
        
        return count;
    }
    
    private int generateIOSIcons(String baseDir) throws IOException {
        File iosDir = new File(baseDir, "ios");
        iosDir.mkdirs();
        int count = 0;
        
        for (Map.Entry<String, int[]> entry : IOS_SIZES.entrySet()) {
            BufferedImage resized = resizeImage(sourceImage, entry.getValue()[0], entry.getValue()[1]);
            File output = new File(iosDir, entry.getKey() + ".png");
            ImageIO.write(resized, "png", output);
            count++;
        }
        
        return count;
    }
    
    private BufferedImage resizeImage(BufferedImage original, int width, int height) {
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = resized.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2d.drawImage(original, 0, 0, width, height, null);
        g2d.dispose();
        return resized;
    }
}
