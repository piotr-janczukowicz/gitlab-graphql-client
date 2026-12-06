package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiAgenticChatInputBuilder {

    private String resourceId;
    private String content;
    private String namespaceId;
    private GitLabAiCurrentFileInput currentFile;
    private List<GitLabAiAdditionalContextInput> additionalContext;

    private GitLabAiAgenticChatInputBuilder() {}

    public static GitLabAiAgenticChatInputBuilder builder() {
        return new GitLabAiAgenticChatInputBuilder();
    }

    public static GitLabAiAgenticChatInputBuilder builder(final GitLabAiAgenticChatInput from) {
        return new GitLabAiAgenticChatInputBuilder()
                .resourceId(from.resourceId())
                .content(from.content())
                .namespaceId(from.namespaceId())
                .currentFile(from.currentFile())
                .additionalContext(from.additionalContext());
    }

    public GitLabAiAgenticChatInputBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabAiAgenticChatInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabAiAgenticChatInputBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabAiAgenticChatInputBuilder currentFile(final GitLabAiCurrentFileInput currentFile) {
        this.currentFile = currentFile;
        return this;
    }

    public GitLabAiAgenticChatInputBuilder additionalContext(final List<GitLabAiAdditionalContextInput> additionalContext) {
        this.additionalContext = additionalContext;
        return this;
    }

    public GitLabAiAgenticChatInput build() {
        return new GitLabAiAgenticChatInput(resourceId, content, namespaceId, currentFile, additionalContext);
    }
}
