package com.imageEditor.actions;

import com.imageEditor.ui.IconGeneratorDialog;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class GenerateIconsAction extends AnAction {
    
    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        
        if (project != null && file != null && isImageFile(file)) {
            try {
                BufferedImage image = ImageIO.read(file.getInputStream());
                IconGeneratorDialog dialog = new IconGeneratorDialog(null, image, project);
                dialog.setVisible(true);
            } catch (Exception ex) {
                Messages.showErrorDialog("Failed to load image: " + ex.getMessage(),
                        "Error");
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
