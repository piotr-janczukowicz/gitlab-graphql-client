package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingDismissInputBuilder {

    private String clientMutationId;
    private String uuid;
    private String comment;
    private GitLabVulnerabilityDismissalReason dismissalReason;
    private String projectPath;

    private GitLabSecurityFindingDismissInputBuilder() {}

    public static GitLabSecurityFindingDismissInputBuilder builder() {
        return new GitLabSecurityFindingDismissInputBuilder();
    }

    public static GitLabSecurityFindingDismissInputBuilder builder(final GitLabSecurityFindingDismissInput from) {
        return new GitLabSecurityFindingDismissInputBuilder()
                .clientMutationId(from.clientMutationId())
                .uuid(from.uuid())
                .comment(from.comment())
                .dismissalReason(from.dismissalReason())
                .projectPath(from.projectPath());
    }

    public GitLabSecurityFindingDismissInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingDismissInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingDismissInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabSecurityFindingDismissInputBuilder dismissalReason(final GitLabVulnerabilityDismissalReason dismissalReason) {
        this.dismissalReason = dismissalReason;
        return this;
    }

    public GitLabSecurityFindingDismissInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityFindingDismissInput build() {
        return new GitLabSecurityFindingDismissInput(clientMutationId, uuid, comment, dismissalReason, projectPath);
    }
}
