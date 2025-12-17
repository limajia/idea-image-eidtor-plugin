package com.imageEditor.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.ui.Messages;
import org.jetbrains.annotations.NotNull;

public class ColorPickerAction extends AnAction {
    
    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Messages.showInfoMessage("Color Picker feature is available in the Image Editor.\n" +
                "Open an image and click the 'Color Picker' button in the Developer Tools panel.",
                "Color Picker");
    }
}
