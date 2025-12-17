package com.imageEditor.core;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class ImageState {
    
    private BufferedImage originalImage;
    private Stack<BufferedImage> undoStack = new Stack<>();
    private Stack<BufferedImage> redoStack = new Stack<>();
    private BufferedImage tempImage;
    private final List<Runnable> changeListeners = new ArrayList<>();
    
    public void setInitialImage(BufferedImage image) {
        this.originalImage = copyImage(image);
        undoStack.clear();
        redoStack.clear();
        undoStack.push(copyImage(image));
        notifyListeners();
    }
    
    public void pushState(BufferedImage image) {
        undoStack.push(copyImage(image));
        redoStack.clear();
        tempImage = null;
        notifyListeners();
    }
    
    public void setTempImage(BufferedImage image) {
        this.tempImage = image;
        notifyListeners();
    }
    
    public BufferedImage getCurrentImage() {
        if (tempImage != null) return tempImage;
        return undoStack.isEmpty() ? null : undoStack.peek();
    }
    
    public BufferedImage getOriginalImage() {
        return originalImage;
    }
    
    public boolean canUndo() {
        return undoStack.size() > 1;
    }
    
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
    
    public void undo() {
        if (canUndo()) {
            redoStack.push(undoStack.pop());
            tempImage = null;
            notifyListeners();
        }
    }
    
    public void redo() {
        if (canRedo()) {
            undoStack.push(redoStack.pop());
            tempImage = null;
            notifyListeners();
        }
    }
    
    public void clear() {
        originalImage = null;
        undoStack.clear();
        redoStack.clear();
        tempImage = null;
        changeListeners.clear();
    }
    
    public void addChangeListener(Runnable listener) {
        changeListeners.add(listener);
    }
    
    private void notifyListeners() {
        for (Runnable listener : changeListeners) {
            listener.run();
        }
    }
    
    private BufferedImage copyImage(BufferedImage source) {
        if (source == null) return null;
        BufferedImage copy = new BufferedImage(source.getWidth(), source.getHeight(), source.getType());
        copy.getGraphics().drawImage(source, 0, 0, null);
        return copy;
    }
}
