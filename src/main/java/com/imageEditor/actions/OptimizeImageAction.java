package com.imageEditor.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

public class OptimizeImageAction extends AnAction {
    
    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        VirtualFile file = e.getData(CommonDataKeys.VIRTUAL_FILE);
        
        if (file != null && isImageFile(file)) {
            Messages.showInfoMessage(
                    "Image optimization feature coming soon!\n" +
                    "This will reduce file size while maintaining quality.",
                    "Optimize Image");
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
