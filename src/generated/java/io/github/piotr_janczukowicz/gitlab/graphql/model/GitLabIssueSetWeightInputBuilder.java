package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabIssueSetWeightInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private OptionalNull<Integer> weight;

    private GitLabIssueSetWeightInputBuilder() {}

    public static GitLabIssueSetWeightInputBuilder builder() {
        return new GitLabIssueSetWeightInputBuilder();
    }

    public static GitLabIssueSetWeightInputBuilder builder(final GitLabIssueSetWeightInput from) {
        return new GitLabIssueSetWeightInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .weight(from.weight());
    }

    public GitLabIssueSetWeightInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetWeightInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetWeightInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetWeightInputBuilder weight(final OptionalNull<Integer> weight) {
        this.weight = weight;
        return this;
    }

    public GitLabIssueSetWeightInput build() {
        return new GitLabIssueSetWeightInput(clientMutationId, projectPath, iid, weight);
    }
}
