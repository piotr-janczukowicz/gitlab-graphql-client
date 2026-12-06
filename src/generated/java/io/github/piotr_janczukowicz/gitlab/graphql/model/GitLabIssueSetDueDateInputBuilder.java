package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;

@Generated
public final class GitLabIssueSetDueDateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private OptionalNull<Instant> dueDate;

    private GitLabIssueSetDueDateInputBuilder() {}

    public static GitLabIssueSetDueDateInputBuilder builder() {
        return new GitLabIssueSetDueDateInputBuilder();
    }

    public static GitLabIssueSetDueDateInputBuilder builder(final GitLabIssueSetDueDateInput from) {
        return new GitLabIssueSetDueDateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .dueDate(from.dueDate());
    }

    public GitLabIssueSetDueDateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueSetDueDateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueSetDueDateInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueSetDueDateInputBuilder dueDate(final OptionalNull<Instant> dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabIssueSetDueDateInput build() {
        return new GitLabIssueSetDueDateInput(clientMutationId, projectPath, iid, dueDate);
    }
}
