package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingCreateIssueInputBuilder {

    private String clientMutationId;
    private String uuid;
    private String project;

    private GitLabSecurityFindingCreateIssueInputBuilder() {}

    public static GitLabSecurityFindingCreateIssueInputBuilder builder() {
        return new GitLabSecurityFindingCreateIssueInputBuilder();
    }

    public static GitLabSecurityFindingCreateIssueInputBuilder builder(final GitLabSecurityFindingCreateIssueInput from) {
        return new GitLabSecurityFindingCreateIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .uuid(from.uuid())
                .project(from.project());
    }

    public GitLabSecurityFindingCreateIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingCreateIssueInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingCreateIssueInputBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabSecurityFindingCreateIssueInput build() {
        return new GitLabSecurityFindingCreateIssueInput(clientMutationId, uuid, project);
    }
}
