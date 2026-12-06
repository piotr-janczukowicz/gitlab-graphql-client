package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabIntegrationExclusionDeleteInputBuilder {

    private String clientMutationId;
    private GitLabIntegrationType integrationName;
    private List<String> projectIds;
    private List<String> groupIds;

    private GitLabIntegrationExclusionDeleteInputBuilder() {}

    public static GitLabIntegrationExclusionDeleteInputBuilder builder() {
        return new GitLabIntegrationExclusionDeleteInputBuilder();
    }

    public static GitLabIntegrationExclusionDeleteInputBuilder builder(final GitLabIntegrationExclusionDeleteInput from) {
        return new GitLabIntegrationExclusionDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .integrationName(from.integrationName())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabIntegrationExclusionDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIntegrationExclusionDeleteInputBuilder integrationName(final GitLabIntegrationType integrationName) {
        this.integrationName = integrationName;
        return this;
    }

    public GitLabIntegrationExclusionDeleteInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabIntegrationExclusionDeleteInputBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabIntegrationExclusionDeleteInput build() {
        return new GitLabIntegrationExclusionDeleteInput(clientMutationId, integrationName, projectIds, groupIds);
    }
}
