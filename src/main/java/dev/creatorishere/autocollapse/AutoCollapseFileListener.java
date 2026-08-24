package dev.creatorishere.autocollapse;

import com.intellij.codeInsight.folding.CodeFoldingManager;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.FoldRegion;
import com.intellij.openapi.fileEditor.FileEditor;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.fileEditor.FileEditorManagerListener;
import com.intellij.openapi.fileEditor.TextEditor;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class AutoCollapseFileListener implements FileEditorManagerListener {
    private final Set<VirtualFile> openedFiles = ConcurrentHashMap.newKeySet();

    @Override
    public void fileOpened(
        @NotNull FileEditorManager source,
        @NotNull VirtualFile file
    ) {
        if (!openedFiles.add(file)) {
            return;
        }

        Project project = source.getProject();

        for (FileEditor fileEditor : source.getEditors(file)) {
            if (fileEditor instanceof TextEditor textEditor) {
                Editor editor = textEditor.getEditor();
                source.runWhenLoaded(editor, () -> collapseWhenReady(project, editor));
            }
        }
    }

    private static void collapseWhenReady(Project project, Editor editor) {
        ApplicationManager.getApplication().invokeLater(() -> {
            if (project.isDisposed() || editor.isDisposed()) {
                return;
            }

            CodeFoldingManager.getInstance(project).updateFoldRegions(editor);
            editor.getFoldingModel().runBatchFoldingOperation(() -> {
                for (FoldRegion region : editor.getFoldingModel().getAllFoldRegions()) {
                    if (region.isValid() && region.isExpanded()) {
                        region.setExpanded(false);
                    }
                }
            });
        });
    }
}
