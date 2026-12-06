package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingConfirmInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String uuid;
    private String comment;

    private GitLabSecurityFindingConfirmInputBuilder() {}

    public static GitLabSecurityFindingConfirmInputBuilder builder() {
        return new GitLabSecurityFindingConfirmInputBuilder();
    }

    public static GitLabSecurityFindingConfirmInputBuilder builder(final GitLabSecurityFindingConfirmInput from) {
        return new GitLabSecurityFindingConfirmInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .uuid(from.uuid())
                .comment(from.comment());
    }

    public GitLabSecurityFindingConfirmInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingConfirmInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityFindingConfirmInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingConfirmInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabSecurityFindingConfirmInput build() {
        return new GitLabSecurityFindingConfirmInput(clientMutationId, projectPath, uuid, comment);
    }
}
