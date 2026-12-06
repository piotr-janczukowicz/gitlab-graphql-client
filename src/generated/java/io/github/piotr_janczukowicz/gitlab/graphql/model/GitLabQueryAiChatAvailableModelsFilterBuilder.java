package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiChatAvailableModelsFilterBuilder {

    private String rootNamespaceId;
    private String namespaceId;
    private String projectId;

    private GitLabQueryAiChatAvailableModelsFilterBuilder() {}

    public static GitLabQueryAiChatAvailableModelsFilterBuilder builder() {
        return new GitLabQueryAiChatAvailableModelsFilterBuilder();
    }

    public static GitLabQueryAiChatAvailableModelsFilterBuilder builder(final GitLabQueryAiChatAvailableModelsFilter from) {
        return new GitLabQueryAiChatAvailableModelsFilterBuilder()
                .rootNamespaceId(from.rootNamespaceId())
                .namespaceId(from.namespaceId())
                .projectId(from.projectId());
    }

    public GitLabQueryAiChatAvailableModelsFilterBuilder rootNamespaceId(final String rootNamespaceId) {
        this.rootNamespaceId = rootNamespaceId;
        return this;
    }

    public GitLabQueryAiChatAvailableModelsFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryAiChatAvailableModelsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryAiChatAvailableModelsFilter build() {
        return new GitLabQueryAiChatAvailableModelsFilter(rootNamespaceId, namespaceId, projectId);
    }
}
