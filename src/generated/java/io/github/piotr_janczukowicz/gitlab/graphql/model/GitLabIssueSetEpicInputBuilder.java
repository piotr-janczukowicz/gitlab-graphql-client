package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabIssueSetEpicInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private OptionalNull<String> epicId;

    private GitLabIssueSetEpicInputBuilder() {}

    public static GitLabIssueSetEpicInputBuilder builder() {
        return new GitLabIssueSetEpicInputBuilder();
    }

    public static GitLabIssueSetEpicInputBuilder builder(final GitLabIssueSetEpicInput from) {
        return new GitLabIssueSetEpicInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .epicId(from.epicId());
    }

    public GitLabIssueSetEpicInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetEpicInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetEpicInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetEpicInputBuilder epicId(final OptionalNull<String> epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabIssueSetEpicInput build() {
        return new GitLabIssueSetEpicInput(clientMutationId, projectPath, iid, epicId);
    }
}
