package com.imageEditor.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;

public class ConvertImageAction extends AnAction {
    
    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        
        if (file != null && isImageFile(file)) {
            String[] formats = {"PNG", "JPEG", "GIF", "BMP"};
            String format = Messages.showEditableChooseDialog(
                    "Select target format:",
                    "Convert Image Format",
                    null,
                    formats,
                    "PNG",
                    null
            );
            
            if (format != null) {
                try {
                    BufferedImage image = ImageIO.read(file.getInputStream());
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    ImageIO.write(image, format.toLowerCase(), baos);
                    
                    String newName = file.getNameWithoutExtension() + "." + format.toLowerCase();
                    File outputFile = new File(file.getParent().getPath(), newName);
                    
                    ImageIO.write(image, format.toLowerCase(), outputFile);
                    file.getParent().refresh(false, false);
                    
                    Messages.showInfoMessage("Image converted successfully to " + format,
                            "Success");
                } catch (Exception ex) {
                    Messages.showErrorDialog("Failed to convert image: " + ex.getMessage(),
                            "Error");
                }
            }
        }
    }
    
    @Override
    public void update(@NotNull AnActionEvent e) {
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        e.getPresentation().setEnabled(file != null && isImageFile(file));
    }
    
    private boolean isImageFile(VirtualFile file) {
        String extension = file.getExtension();
        if (extension == null) return false;
        extension = extension.toLowerCase();
        return extension.equals("png") || extension.equals("jpg") || 
               extension.equals("jpeg") || extension.equals("gif") || 
               extension.equals("bmp");
    }
}
