package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRefreshSecurityFindingTokenStatusInputBuilder {

    private String clientMutationId;
    private String securityFindingUuid;
    private String projectPath;

    private GitLabRefreshSecurityFindingTokenStatusInputBuilder() {}

    public static GitLabRefreshSecurityFindingTokenStatusInputBuilder builder() {
        return new GitLabRefreshSecurityFindingTokenStatusInputBuilder();
    }

    public static GitLabRefreshSecurityFindingTokenStatusInputBuilder builder(final GitLabRefreshSecurityFindingTokenStatusInput from) {
        return new GitLabRefreshSecurityFindingTokenStatusInputBuilder()
                .clientMutationId(from.clientMutationId())
                .securityFindingUuid(from.securityFindingUuid())
                .projectPath(from.projectPath());
    }

    public GitLabRefreshSecurityFindingTokenStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRefreshSecurityFindingTokenStatusInputBuilder securityFindingUuid(final String securityFindingUuid) {
        this.securityFindingUuid = securityFindingUuid;
        return this;
    }

    public GitLabRefreshSecurityFindingTokenStatusInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabRefreshSecurityFindingTokenStatusInput build() {
        return new GitLabRefreshSecurityFindingTokenStatusInput(clientMutationId, securityFindingUuid, projectPath);
    }
}
