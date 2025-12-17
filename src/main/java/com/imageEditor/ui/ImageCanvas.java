package com.imageEditor.ui;

import com.imageEditor.core.ImageState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class ImageCanvas extends JPanel {
    
    private final ImageState imageState;
    private double scale = 1.0;
    private Point dragStart;
    private Point offset = new Point(0, 0);
    
    private boolean cropMode = false;
    private Rectangle cropRect;
    private Point cropStart;
    
    private boolean colorPickerMode = false;
    
    public ImageCanvas(ImageState imageState) {
        this.imageState = imageState;
        setBackground(Color.GRAY);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (cropMode) {
                    cropStart = e.getPoint();
                    cropRect = new Rectangle(cropStart);
                } else if (colorPickerMode) {
                    pickColor(e.getPoint());
                } else {
                    dragStart = e.getPoint();
                }
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                if (cropMode && cropRect != null) {
                    applyCrop();
                }
                dragStart = null;
            }
        });
        
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (cropMode && cropStart != null) {
                    int x = Math.min(cropStart.x, e.getX());
                    int y = Math.min(cropStart.y, e.getY());
                    int width = Math.abs(e.getX() - cropStart.x);
                    int height = Math.abs(e.getY() - cropStart.y);
                    cropRect = new Rectangle(x, y, width, height);
                    repaint();
                } else if (dragStart != null) {
                    int dx = e.getX() - dragStart.x;
                    int dy = e.getY() - dragStart.y;
                    offset.translate(dx, dy);
                    dragStart = e.getPoint();
                    repaint();
                }
            }
        });
        
        addMouseWheelListener(e -> {
            if (e.isControlDown()) {
                if (e.getWheelRotation() < 0) {
                    zoomIn();
                } else {
                    zoomOut();
                }
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        
        BufferedImage image = imageState.getCurrentImage();
        if (image != null) {
            int imgWidth = (int) (image.getWidth() * scale);
            int imgHeight = (int) (image.getHeight() * scale);
            
            int x = (getWidth() - imgWidth) / 2 + offset.x;
            int y = (getHeight() - imgHeight) / 2 + offset.y;
            
            g2d.drawImage(image, x, y, imgWidth, imgHeight, null);
            
            if (cropMode && cropRect != null) {
                g2d.setColor(new Color(0, 0, 0, 100));
                g2d.fill(cropRect);
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0));
                g2d.draw(cropRect);
            }
        }
    }
    
    public void zoomIn() {
        scale *= 1.2;
        repaint();
    }
    
    public void zoomOut() {
        scale /= 1.2;
        repaint();
    }
    
    public void resetZoom() {
        scale = 1.0;
        offset = new Point(0, 0);
        repaint();
    }
    
    public void fitToWindow() {
        BufferedImage image = imageState.getCurrentImage();
        if (image != null) {
            double scaleX = (double) getWidth() / image.getWidth();
            double scaleY = (double) getHeight() / image.getHeight();
            scale = Math.min(scaleX, scaleY) * 0.9;
            offset = new Point(0, 0);
            repaint();
        }
    }
    
    public void startCropMode() {
        cropMode = true;
        colorPickerMode = false;
        setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
    }
    
    public void startColorPickerMode() {
        colorPickerMode = true;
        cropMode = false;
        setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
    }
    
    private void applyCrop() {
        if (cropRect != null && cropRect.width > 0 && cropRect.height > 0) {
            BufferedImage image = imageState.getCurrentImage();
            if (image != null) {
                int x = (int) ((cropRect.x - (getWidth() - image.getWidth() * scale) / 2 - offset.x) / scale);
                int y = (int) ((cropRect.y - (getHeight() - image.getHeight() * scale) / 2 - offset.y) / scale);
                int width = (int) (cropRect.width / scale);
                int height = (int) (cropRect.height / scale);
                
                x = Math.max(0, Math.min(x, image.getWidth() - 1));
                y = Math.max(0, Math.min(y, image.getHeight() - 1));
                width = Math.min(width, image.getWidth() - x);
                height = Math.min(height, image.getHeight() - y);
                
                if (width > 0 && height > 0) {
                    BufferedImage cropped = image.getSubimage(x, y, width, height);
                    imageState.pushState(cropped);
                }
            }
        }
        cropMode = false;
        cropRect = null;
        setCursor(Cursor.getDefaultCursor());
        repaint();
    }
    
    private void pickColor(Point point) {
        BufferedImage image = imageState.getCurrentImage();
        if (image != null) {
            int x = (int) ((point.x - (getWidth() - image.getWidth() * scale) / 2 - offset.x) / scale);
            int y = (int) ((point.y - (getHeight() - image.getHeight() * scale) / 2 - offset.y) / scale);
            
            if (x >= 0 && x < image.getWidth() && y >= 0 && y < image.getHeight()) {
                int rgb = image.getRGB(x, y);
                Color color = new Color(rgb);
                String hex = String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
                
                JOptionPane.showMessageDialog(this, 
                    "Color: " + hex + "\nRGB: " + color.getRed() + ", " + color.getGreen() + ", " + color.getBlue(),
                    "Color Picked", JOptionPane.INFORMATION_MESSAGE);
            }
        }
        colorPickerMode = false;
        setCursor(Cursor.getDefaultCursor());
    }
}
