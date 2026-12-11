package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabSnippetBlobActionInputTypeBuilder {

    private GitLabSnippetBlobActionEnum action;
    private String previousPath;
    private String filePath;
    private String content;
    private Upload contentFile;

    private GitLabSnippetBlobActionInputTypeBuilder() {}

    public static GitLabSnippetBlobActionInputTypeBuilder builder() {
        return new GitLabSnippetBlobActionInputTypeBuilder();
    }

    public static GitLabSnippetBlobActionInputTypeBuilder builder(final GitLabSnippetBlobActionInputType from) {
        return new GitLabSnippetBlobActionInputTypeBuilder()
                .action(from.action())
                .previousPath(from.previousPath())
                .filePath(from.filePath())
                .content(from.content())
                .contentFile(from.contentFile());
    }

    public GitLabSnippetBlobActionInputTypeBuilder action(final GitLabSnippetBlobActionEnum action) {
        this.action = action;
        return this;
    }

    public GitLabSnippetBlobActionInputTypeBuilder previousPath(final String previousPath) {
        this.previousPath = previousPath;
        return this;
    }

    public GitLabSnippetBlobActionInputTypeBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabSnippetBlobActionInputTypeBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabSnippetBlobActionInputTypeBuilder contentFile(final Upload contentFile) {
        this.contentFile = contentFile;
        return this;
    }

    public GitLabSnippetBlobActionInputType build() {
        return new GitLabSnippetBlobActionInputType(action, previousPath, filePath, content, contentFile);
    }
}
