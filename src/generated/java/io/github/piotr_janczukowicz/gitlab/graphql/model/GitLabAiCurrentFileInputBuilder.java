package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCurrentFileInputBuilder {

    private String fileName;
    private String selectedText;
    private String contentAboveCursor;
    private String contentBelowCursor;

    private GitLabAiCurrentFileInputBuilder() {}

    public static GitLabAiCurrentFileInputBuilder builder() {
        return new GitLabAiCurrentFileInputBuilder();
    }

    public static GitLabAiCurrentFileInputBuilder builder(final GitLabAiCurrentFileInput from) {
        return new GitLabAiCurrentFileInputBuilder()
                .fileName(from.fileName())
                .selectedText(from.selectedText())
                .contentAboveCursor(from.contentAboveCursor())
                .contentBelowCursor(from.contentBelowCursor());
    }

    public GitLabAiCurrentFileInputBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabAiCurrentFileInputBuilder selectedText(final String selectedText) {
        this.selectedText = selectedText;
        return this;
    }

    public GitLabAiCurrentFileInputBuilder contentAboveCursor(final String contentAboveCursor) {
        this.contentAboveCursor = contentAboveCursor;
        return this;
    }

    public GitLabAiCurrentFileInputBuilder contentBelowCursor(final String contentBelowCursor) {
        this.contentBelowCursor = contentBelowCursor;
        return this;
    }

    public GitLabAiCurrentFileInput build() {
        return new GitLabAiCurrentFileInput(fileName, selectedText, contentAboveCursor, contentBelowCursor);
    }
}
