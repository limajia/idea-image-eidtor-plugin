package com.imageEditor.actions;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.ui.Messages;
import org.jetbrains.annotations.NotNull;

public class Base64ConverterAction extends AnAction {
    
    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Messages.showInfoMessage("Base64 Converter is available in the Image Editor.\n" +
                "Open an image and click the 'Base64 Export' button in the Developer Tools panel.",
                "Base64 Converter");
    }
}
