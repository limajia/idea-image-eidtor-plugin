package com.imageEditor.ui;

import com.imageEditor.core.ImageProcessor;
import com.imageEditor.core.ImageState;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ImageEditorPanel extends JPanel {
    
    private final Project project;
    private final VirtualFile file;
    private final ImageState imageState;
    private final ImageProcessor processor;
    
    private ImageCanvas canvas;
    private JToolBar toolbar;
    private JPanel controlPanel;
    private boolean modified = false;
    
    public ImageEditorPanel(Project project, VirtualFile file) {
        this.project = project;
        this.file = file;
        this.imageState = new ImageState();
        this.processor = new ImageProcessor();
        
        setLayout(new BorderLayout());
        initComponents();
        loadImage();
    }
    
    private void initComponents() {
        // 工具栏 - 添加滚动支持
        toolbar = createToolbar();
        JScrollPane toolbarScrollPane = new JScrollPane(toolbar);
        toolbarScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        toolbarScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        toolbarScrollPane.setBorder(null);
        add(toolbarScrollPane, BorderLayout.NORTH);
        
        // 画布 - 已有滚动条
        canvas = new ImageCanvas(imageState);
        JScrollPane scrollPane = new JScrollPane(canvas);
        add(scrollPane, BorderLayout.CENTER);
        
        // 右侧控制面板 - 添加滚动支持
        controlPanel = createControlPanel();
        JScrollPane controlScrollPane = new JScrollPane(controlPanel);
        controlScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        controlScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        controlScrollPane.setBorder(null);
        add(controlScrollPane, BorderLayout.EAST);
    }
    
    private JToolBar createToolbar() {
        JToolBar bar = new JToolBar();
        bar.setFloatable(false);
        
        addButton(bar, "Save", e -> saveImage());
        bar.addSeparator();
        
        addButton(bar, "Zoom In", e -> canvas.zoomIn());
        addButton(bar, "Zoom Out", e -> canvas.zoomOut());
        addButton(bar, "Fit", e -> canvas.fitToWindow());
        addButton(bar, "100%", e -> canvas.resetZoom());
        bar.addSeparator();
        
        addButton(bar, "Rotate ↻", e -> rotateImage(90));
        addButton(bar, "Rotate ↺", e -> rotateImage(-90));
        addButton(bar, "Flip H", e -> flipImage(true));
        addButton(bar, "Flip V", e -> flipImage(false));
        bar.addSeparator();
        
        addButton(bar, "Crop", e -> showCropDialog());
        addButton(bar, "Resize", e -> showResizeDialog());
        bar.addSeparator();
        
        addButton(bar, "Undo", e -> undo());
        addButton(bar, "Redo", e -> redo());
        
        return bar;
    }
    
    private JPanel createControlPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        // 移除固定高度，让滚动条自动处理
        panel.setPreferredSize(new Dimension(250, 600)); // 设置最小高度
        
        panel.add(createInfoPanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createFiltersPanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createToolsPanel());
        panel.add(Box.createVerticalGlue()); // 添加弹性空间
        
        return panel;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Image Info"));
        
        panel.add(new JLabel("Size:"));
        JLabel sizeLabel = new JLabel("-");
        panel.add(sizeLabel);
        
        panel.add(new JLabel("Format:"));
        panel.add(new JLabel(file.getExtension()));
        
        panel.add(new JLabel("File Size:"));
        panel.add(new JLabel(formatFileSize(file.getLength())));
        
        imageState.addChangeListener(() -> {
            BufferedImage img = imageState.getCurrentImage();
            if (img != null) {
                sizeLabel.setText(img.getWidth() + "×" + img.getHeight());
            }
        });
        
        return panel;
    }
    
    private JPanel createFiltersPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Filters"));
        
        addSlider(panel, "Brightness", -100, 100, 0, value -> applyBrightness(value));
        addSlider(panel, "Contrast", -100, 100, 0, value -> applyContrast(value));
        addSlider(panel, "Saturation", -100, 100, 0, value -> applySaturation(value));
        
        addButton(panel, "Blur", e -> applyBlur());
        addButton(panel, "Sharpen", e -> applySharpen());
        addButton(panel, "Grayscale", e -> applyGrayscale());
        
        return panel;
    }
    
    private JPanel createToolsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Developer Tools"));
        
        addButton(panel, "Color Picker", e -> showColorPicker());
        addButton(panel, "Generate Icons", e -> showIconGenerator());
        addButton(panel, "Base64 Export", e -> exportBase64());
        addButton(panel, "Optimize", e -> optimizeImage());
        
        return panel;
    }
    
    private void addButton(Container container, String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.addActionListener(listener);
        if (container instanceof JToolBar) {
            container.add(button);
        } else {
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.setMaximumSize(new Dimension(Integer.MAX_VALUE, button.getPreferredSize().height));
            container.add(button);
            if (container instanceof JPanel) {
                ((JPanel) container).add(Box.createVerticalStrut(5));
            }
        }
    }
    
    private void addSlider(JPanel panel, String label, int min, int max, int value, SliderListener listener) {
        JLabel titleLabel = new JLabel(label + ":");
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(titleLabel);
        
        JSlider slider = new JSlider(min, max, value);
        slider.setAlignmentX(Component.LEFT_ALIGNMENT);
        slider.setMaximumSize(new Dimension(Integer.MAX_VALUE, slider.getPreferredSize().height));
        
        JLabel valueLabel = new JLabel(String.valueOf(value));
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        slider.addChangeListener(e -> {
            int val = slider.getValue();
            valueLabel.setText(String.valueOf(val));
            if (!slider.getValueIsAdjusting()) {
                listener.onValueChanged(val);
            }
        });
        
        panel.add(slider);
        panel.add(valueLabel);
        panel.add(Box.createVerticalStrut(10));
    }
    
    private void loadImage() {
        try {
            BufferedImage image = processor.loadImage(file.getInputStream());
            imageState.setInitialImage(image);
            canvas.repaint();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to load image: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void saveImage() {
        try {
            BufferedImage image = imageState.getCurrentImage();
            if (image != null) {
                processor.saveImage(image, file);
                modified = false;
                JOptionPane.showMessageDialog(this, "Image saved successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save image: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void rotateImage(int degrees) {
        BufferedImage rotated = processor.rotate(imageState.getCurrentImage(), degrees);
        imageState.pushState(rotated);
        modified = true;
        canvas.repaint();
    }
    
    private void flipImage(boolean horizontal) {
        BufferedImage flipped = processor.flip(imageState.getCurrentImage(), horizontal);
        imageState.pushState(flipped);
        modified = true;
        canvas.repaint();
    }
    
    private void showCropDialog() {
        canvas.startCropMode();
    }
    
    private void showResizeDialog() {
        BufferedImage current = imageState.getCurrentImage();
        if (current == null) return;
        
        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField widthField = new JTextField(String.valueOf(current.getWidth()));
        JTextField heightField = new JTextField(String.valueOf(current.getHeight()));
        
        panel.add(new JLabel("Width:"));
        panel.add(widthField);
        panel.add(new JLabel("Height:"));
        panel.add(heightField);
        
        int result = JOptionPane.showConfirmDialog(this, panel, "Resize Image",
                JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                int width = Integer.parseInt(widthField.getText());
                int height = Integer.parseInt(heightField.getText());
                BufferedImage resized = processor.resize(current, width, height);
                imageState.pushState(resized);
                modified = true;
                canvas.repaint();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid dimensions",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void applyBrightness(int value) {
        BufferedImage adjusted = processor.adjustBrightness(imageState.getOriginalImage(), value);
        imageState.setTempImage(adjusted);
        canvas.repaint();
    }
    
    private void applyContrast(int value) {
        BufferedImage adjusted = processor.adjustContrast(imageState.getOriginalImage(), value);
        imageState.setTempImage(adjusted);
        canvas.repaint();
    }
    
    private void applySaturation(int value) {
        BufferedImage adjusted = processor.adjustSaturation(imageState.getOriginalImage(), value);
        imageState.setTempImage(adjusted);
        canvas.repaint();
    }
    
    private void applyBlur() {
        BufferedImage blurred = processor.blur(imageState.getCurrentImage());
        imageState.pushState(blurred);
        modified = true;
        canvas.repaint();
    }
    
    private void applySharpen() {
        BufferedImage sharpened = processor.sharpen(imageState.getCurrentImage());
        imageState.pushState(sharpened);
        modified = true;
        canvas.repaint();
    }
    
    private void applyGrayscale() {
        BufferedImage gray = processor.grayscale(imageState.getCurrentImage());
        imageState.pushState(gray);
        modified = true;
        canvas.repaint();
    }
    
    private void showColorPicker() {
        canvas.startColorPickerMode();
    }
    
    private void showIconGenerator() {
        new IconGeneratorDialog(this, imageState.getCurrentImage(), project).setVisible(true);
    }
    
    private void exportBase64() {
        new Base64Dialog(this, imageState.getCurrentImage()).setVisible(true);
    }
    
    private void optimizeImage() {
        JOptionPane.showMessageDialog(this, "Image optimization coming soon!",
                "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void undo() {
        if (imageState.canUndo()) {
            imageState.undo();
            canvas.repaint();
        }
    }
    
    private void redo() {
        if (imageState.canRedo()) {
            imageState.redo();
            canvas.repaint();
        }
    }
    
    private String formatFileSize(long size) {
        if (size < 1024) return size + " B";
        if (size < 1024 * 1024) return String.format("%.1f KB", size / 1024.0);
        return String.format("%.1f MB", size / (1024.0 * 1024.0));
    }
    
    public boolean isModified() {
        return modified;
    }
    
    public void dispose() {
        imageState.clear();
    }
    
    @FunctionalInterface
    interface SliderListener {
        void onValueChanged(int value);
    }
}
