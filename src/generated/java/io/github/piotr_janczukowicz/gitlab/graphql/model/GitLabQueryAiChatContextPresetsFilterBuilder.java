package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiChatContextPresetsFilterBuilder {

    private Integer questionCount;
    private String url;
    private String resourceId;
    private String projectId;
    private String namespaceId;
    private String foundationalAgentReference;

    private GitLabQueryAiChatContextPresetsFilterBuilder() {}

    public static GitLabQueryAiChatContextPresetsFilterBuilder builder() {
        return new GitLabQueryAiChatContextPresetsFilterBuilder();
    }

    public static GitLabQueryAiChatContextPresetsFilterBuilder builder(final GitLabQueryAiChatContextPresetsFilter from) {
        return new GitLabQueryAiChatContextPresetsFilterBuilder()
                .questionCount(from.questionCount())
                .url(from.url())
                .resourceId(from.resourceId())
                .projectId(from.projectId())
                .namespaceId(from.namespaceId())
                .foundationalAgentReference(from.foundationalAgentReference());
    }

    public GitLabQueryAiChatContextPresetsFilterBuilder questionCount(final Integer questionCount) {
        this.questionCount = questionCount;
        return this;
    }

    public GitLabQueryAiChatContextPresetsFilterBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabQueryAiChatContextPresetsFilterBuilder resourceId(final String resourceId) {
        this.resourceId = resourceId;
        return this;
    }

    public GitLabQueryAiChatContextPresetsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryAiChatContextPresetsFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryAiChatContextPresetsFilterBuilder foundationalAgentReference(final String foundationalAgentReference) {
        this.foundationalAgentReference = foundationalAgentReference;
        return this;
    }

    public GitLabQueryAiChatContextPresetsFilter build() {
        return new GitLabQueryAiChatContextPresetsFilter(questionCount, url, resourceId, projectId, namespaceId, foundationalAgentReference);
    }
}
