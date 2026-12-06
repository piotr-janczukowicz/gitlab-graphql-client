package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder {

    private String clientMutationId;
    private List<String> projectIds;
    private Boolean resolvedOnDefaultBranch;

    private GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder() {}

    public static GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder builder() {
        return new GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder();
    }

    public static GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder builder(final GitLabVulnerabilitiesRemoveAllFromProjectInput from) {
        return new GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectIds(from.projectIds())
                .resolvedOnDefaultBranch(from.resolvedOnDefaultBranch());
    }

    public GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabVulnerabilitiesRemoveAllFromProjectInputBuilder resolvedOnDefaultBranch(final Boolean resolvedOnDefaultBranch) {
        this.resolvedOnDefaultBranch = resolvedOnDefaultBranch;
        return this;
    }

    public GitLabVulnerabilitiesRemoveAllFromProjectInput build() {
        return new GitLabVulnerabilitiesRemoveAllFromProjectInput(clientMutationId, projectIds, resolvedOnDefaultBranch);
    }
}
