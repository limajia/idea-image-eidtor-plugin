package com.imageEditor.editor;

import com.imageEditor.ui.ImageEditorPanel;
import com.intellij.openapi.fileEditor.FileEditor;
import com.intellij.openapi.fileEditor.FileEditorState;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.util.UserDataHolderBase;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.beans.PropertyChangeListener;

public class ImageFileEditor extends UserDataHolderBase implements FileEditor {
    
    private final Project project;
    private final VirtualFile file;
    private final ImageEditorPanel editorPanel;
    
    public ImageFileEditor(@NotNull Project project, @NotNull VirtualFile file) {
        this.project = project;
        this.file = file;
        this.editorPanel = new ImageEditorPanel(project, file);
    }
    
    @Override
    public @NotNull JComponent getComponent() {
        return editorPanel;
    }
    
    @Override
    public @Nullable JComponent getPreferredFocusedComponent() {
        return editorPanel;
    }
    
    @Override
    public @Nls(capitalization = Nls.Capitalization.Title) @NotNull String getName() {
        return "Image Editor";
    }
    
    @Override
    public void setState(@NotNull FileEditorState state) {
    }
    
    @Override
    public boolean isModified() {
        return editorPanel.isModified();
    }
    
    @Override
    public boolean isValid() {
        return file.isValid();
    }
    
    @Override
    public void addPropertyChangeListener(@NotNull PropertyChangeListener listener) {
    }
    
    @Override
    public void removePropertyChangeListener(@NotNull PropertyChangeListener listener) {
    }
    
    @Override
    public void dispose() {
        editorPanel.dispose();
    }
    
    @Override
    public @Nullable VirtualFile getFile() {
        return file;
    }
}
