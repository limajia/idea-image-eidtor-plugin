package com.imageEditor.toolWindow;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.ui.content.Content;
import com.intellij.ui.content.ContentFactory;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;

public class ImageEditorToolWindowFactory implements ToolWindowFactory {
    
    @Override
    public void createToolWindowContent(@NotNull Project project, @NotNull ToolWindow toolWindow) {
        ImageEditorToolWindow window = new ImageEditorToolWindow(project);
        ContentFactory contentFactory = ContentFactory.getInstance();
        Content content = contentFactory.createContent(window.getContent(), "", false);
        toolWindow.getContentManager().addContent(content);
    }
    
    private static class ImageEditorToolWindow {
        private final JPanel mainPanel;
        
        public ImageEditorToolWindow(Project project) {
            mainPanel = new JPanel(new BorderLayout());
            
            JLabel label = new JLabel("<html><center>" +
                    "<h2>Image Editor Pro</h2>" +
                    "<p>Open an image file to start editing</p>" +
                    "<br>" +
                    "<p><b>Features:</b></p>" +
                    "<ul>" +
                    "<li>View and edit images</li>" +
                    "<li>Apply filters and effects</li>" +
                    "<li>Generate app icons</li>" +
                    "<li>Color picker</li>" +
                    "<li>Base64 converter</li>" +
                    "</ul>" +
                    "</center></html>", SwingConstants.CENTER);
            
            mainPanel.add(label, BorderLayout.CENTER);
        }
        
        public JComponent getContent() {
            return mainPanel;
        }
    }
}
