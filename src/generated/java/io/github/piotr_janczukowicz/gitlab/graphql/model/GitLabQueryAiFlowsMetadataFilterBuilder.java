package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiFlowsMetadataFilterBuilder {

    private String namespaceId;
    private String projectId;
    private GitLabAiFlowsMetadataClientType clientType;

    private GitLabQueryAiFlowsMetadataFilterBuilder() {}

    public static GitLabQueryAiFlowsMetadataFilterBuilder builder() {
        return new GitLabQueryAiFlowsMetadataFilterBuilder();
    }

    public static GitLabQueryAiFlowsMetadataFilterBuilder builder(final GitLabQueryAiFlowsMetadataFilter from) {
        return new GitLabQueryAiFlowsMetadataFilterBuilder()
                .namespaceId(from.namespaceId())
                .projectId(from.projectId())
                .clientType(from.clientType());
    }

    public GitLabQueryAiFlowsMetadataFilterBuilder namespaceId(final String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }

    public GitLabQueryAiFlowsMetadataFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabQueryAiFlowsMetadataFilterBuilder clientType(final GitLabAiFlowsMetadataClientType clientType) {
        this.clientType = clientType;
        return this;
    }

    public GitLabQueryAiFlowsMetadataFilter build() {
        return new GitLabQueryAiFlowsMetadataFilter(namespaceId, projectId, clientType);
    }
}
