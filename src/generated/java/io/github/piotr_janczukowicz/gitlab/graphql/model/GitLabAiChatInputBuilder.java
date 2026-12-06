package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiChatInputBuilder {

    private String resourceId;
    private String namespaceId;
    private String content;
    private GitLabAiCurrentFileInput currentFile;
    private List<GitLabAiAdditionalContextInput> additionalContext;

    private GitLabAiChatInputBuilder() {}

    public static GitLabAiChatInputBuilder builder() {
        return new GitLabAiChatInputBuilder();
    }

    public static GitLabAiChatInputBuilder builder(final GitLabAiChatInput from) {
        return new GitLabAiChatInputBuilder()
                .resourceId(from.resourceId())
                .namespaceId(from.namespaceId())
                .content(from.content())
                .currentFile(from.currentFile())
                .additionalContext(from.additionalContext());
    }

    public GitLabAiChatInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabAiChatInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAiChatInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabAiChatInputBuilder currentFile(final GitLabAiCurrentFileInput currentFile) {
        this.currentFile = currentFile;
        return this;
    }

    public GitLabAiChatInputBuilder additionalContext(final List<GitLabAiAdditionalContextInput> additionalContext) {
        this.additionalContext = additionalContext;
        return this;
    }

    public GitLabAiChatInput build() {
        return new GitLabAiChatInput(resourceId, namespaceId, content, currentFile, additionalContext);
    }
}
