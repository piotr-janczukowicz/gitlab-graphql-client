package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabIntegrationExclusionCreateInputBuilder {

    private String clientMutationId;
    private GitLabIntegrationType integrationName;
    private List<String> projectIds;
    private List<String> groupIds;

    private GitLabIntegrationExclusionCreateInputBuilder() {}

    public static GitLabIntegrationExclusionCreateInputBuilder builder() {
        return new GitLabIntegrationExclusionCreateInputBuilder();
    }

    public static GitLabIntegrationExclusionCreateInputBuilder builder(final GitLabIntegrationExclusionCreateInput from) {
        return new GitLabIntegrationExclusionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .integrationName(from.integrationName())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabIntegrationExclusionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIntegrationExclusionCreateInputBuilder integrationName(final GitLabIntegrationType integrationName) {
        this.integrationName = integrationName;
        return this;
    }

    public GitLabIntegrationExclusionCreateInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabIntegrationExclusionCreateInputBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabIntegrationExclusionCreateInput build() {
        return new GitLabIntegrationExclusionCreateInput(clientMutationId, integrationName, projectIds, groupIds);
    }
}
