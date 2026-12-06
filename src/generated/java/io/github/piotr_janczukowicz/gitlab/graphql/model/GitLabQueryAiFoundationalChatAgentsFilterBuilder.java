package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiFoundationalChatAgentsFilterBuilder {

    private String projectId;
    private String namespaceId;

    private GitLabQueryAiFoundationalChatAgentsFilterBuilder() {}

    public static GitLabQueryAiFoundationalChatAgentsFilterBuilder builder() {
        return new GitLabQueryAiFoundationalChatAgentsFilterBuilder();
    }

    public static GitLabQueryAiFoundationalChatAgentsFilterBuilder builder(final GitLabQueryAiFoundationalChatAgentsFilter from) {
        return new GitLabQueryAiFoundationalChatAgentsFilterBuilder()
                .projectId(from.projectId())
                .namespaceId(from.namespaceId());
    }

    public GitLabQueryAiFoundationalChatAgentsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryAiFoundationalChatAgentsFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryAiFoundationalChatAgentsFilter build() {
        return new GitLabQueryAiFoundationalChatAgentsFilter(projectId, namespaceId);
    }
}
