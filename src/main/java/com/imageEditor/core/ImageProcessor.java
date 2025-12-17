package com.imageEditor.core;

import com.intellij.openapi.vfs.VirtualFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.*;
import java.io.*;

public class ImageProcessor {
    
    public BufferedImage loadImage(InputStream input) throws IOException {
        return ImageIO.read(input);
    }
    
    public void saveImage(BufferedImage image, VirtualFile file) throws IOException {
        String format = file.getExtension();
        if (format == null) format = "png";
        
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, format, baos);
        
        file.setBinaryContent(baos.toByteArray());
    }
    
    public BufferedImage rotate(BufferedImage image, int degrees) {
        double rads = Math.toRadians(degrees);
        double sin = Math.abs(Math.sin(rads));
        double cos = Math.abs(Math.cos(rads));
        
        int w = image.getWidth();
        int h = image.getHeight();
        int newW = (int) Math.floor(w * cos + h * sin);
        int newH = (int) Math.floor(h * cos + w * sin);
        
        BufferedImage rotated = new BufferedImage(newW, newH, image.getType());
        Graphics2D g2d = rotated.createGraphics();
        
        AffineTransform at = new AffineTransform();
        at.translate((newW - w) / 2.0, (newH - h) / 2.0);
        
        int x = w / 2;
        int y = h / 2;
        at.rotate(rads, x, y);
        
        g2d.setTransform(at);
        g2d.drawImage(image, 0, 0, null);
        g2d.dispose();
        
        return rotated;
    }
    
    public BufferedImage flip(BufferedImage image, boolean horizontal) {
        int w = image.getWidth();
        int h = image.getHeight();
        BufferedImage flipped = new BufferedImage(w, h, image.getType());
        Graphics2D g2d = flipped.createGraphics();
        
        if (horizontal) {
            g2d.drawImage(image, 0, 0, w, h, w, 0, 0, h, null);
        } else {
            g2d.drawImage(image, 0, 0, w, h, 0, h, w, 0, null);
        }
        
        g2d.dispose();
        return flipped;
    }
    
    public BufferedImage resize(BufferedImage image, int width, int height) {
        BufferedImage resized = new BufferedImage(width, height, image.getType());
        Graphics2D g2d = resized.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.drawImage(image, 0, 0, width, height, null);
        g2d.dispose();
        return resized;
    }
    
    public BufferedImage crop(BufferedImage image, int x, int y, int width, int height) {
        return image.getSubimage(x, y, width, height);
    }
    
    public BufferedImage adjustBrightness(BufferedImage image, int value) {
        float scale = 1.0f + (value / 100.0f);
        RescaleOp op = new RescaleOp(scale, 0, null);
        return op.filter(image, null);
    }
    
    public BufferedImage adjustContrast(BufferedImage image, int value) {
        float scale = 1.0f + (value / 100.0f);
        float offset = 128 * (1 - scale);
        RescaleOp op = new RescaleOp(scale, offset, null);
        return op.filter(image, null);
    }
    
    public BufferedImage adjustSaturation(BufferedImage image, int value) {
        float saturation = 1.0f + (value / 100.0f);
        BufferedImage result = new BufferedImage(image.getWidth(), image.getHeight(), image.getType());
        
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int rgb = image.getRGB(x, y);
                Color color = new Color(rgb);
                float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
                hsb[1] = Math.max(0, Math.min(1, hsb[1] * saturation));
                result.setRGB(x, y, Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]));
            }
        }
        
        return result;
    }
    
    public BufferedImage blur(BufferedImage image) {
        float[] matrix = {
            1/9f, 1/9f, 1/9f,
            1/9f, 1/9f, 1/9f,
            1/9f, 1/9f, 1/9f
        };
        
        Kernel kernel = new Kernel(3, 3, matrix);
        ConvolveOp op = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
        return op.filter(image, null);
    }
    
    public BufferedImage sharpen(BufferedImage image) {
        float[] matrix = {
             0, -1,  0,
            -1,  5, -1,
             0, -1,  0
        };
        
        Kernel kernel = new Kernel(3, 3, matrix);
        ConvolveOp op = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
        return op.filter(image, null);
    }
    
    public BufferedImage grayscale(BufferedImage image) {
        BufferedImage gray = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
        Graphics2D g2d = gray.createGraphics();
        g2d.drawImage(image, 0, 0, null);
        g2d.dispose();
        return gray;
    }
    
    public BufferedImage edgeDetection(BufferedImage image) {
        float[] matrix = {
            -1, -1, -1,
            -1,  8, -1,
            -1, -1, -1
        };
        
        Kernel kernel = new Kernel(3, 3, matrix);
        ConvolveOp op = new ConvolveOp(kernel, ConvolveOp.EDGE_NO_OP, null);
        return op.filter(image, null);
    }
}
