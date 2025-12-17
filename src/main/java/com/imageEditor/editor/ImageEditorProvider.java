package com.imageEditor.editor;

import com.intellij.openapi.fileEditor.*;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

public class ImageEditorProvider implements FileEditorProvider {
    
    private static final String EDITOR_TYPE_ID = "ImageEditor";
    private static final String[] SUPPORTED_EXTENSIONS = {"png", "jpg", "jpeg", "gif", "bmp", "webp", "svg"};
    
    @Override
    public boolean accept(@NotNull Project project, @NotNull VirtualFile file) {
        String extension = file.getExtension();
        if (extension == null) return false;
        
        extension = extension.toLowerCase();
        for (String ext : SUPPORTED_EXTENSIONS) {
            if (ext.equals(extension)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public @NotNull FileEditor createEditor(@NotNull Project project, @NotNull VirtualFile file) {
        return new ImageFileEditor(project, file);
    }
    
    @Override
    public @NotNull @NonNls String getEditorTypeId() {
        return EDITOR_TYPE_ID;
    }
    
    @Override
    public @NotNull FileEditorPolicy getPolicy() {
        return FileEditorPolicy.PLACE_BEFORE_DEFAULT_EDITOR;
    }
}
