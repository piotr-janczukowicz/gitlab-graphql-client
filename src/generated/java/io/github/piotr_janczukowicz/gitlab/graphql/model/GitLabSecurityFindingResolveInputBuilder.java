package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingResolveInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String uuid;
    private String comment;

    private GitLabSecurityFindingResolveInputBuilder() {}

    public static GitLabSecurityFindingResolveInputBuilder builder() {
        return new GitLabSecurityFindingResolveInputBuilder();
    }

    public static GitLabSecurityFindingResolveInputBuilder builder(final GitLabSecurityFindingResolveInput from) {
        return new GitLabSecurityFindingResolveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .uuid(from.uuid())
                .comment(from.comment());
    }

    public GitLabSecurityFindingResolveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingResolveInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityFindingResolveInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingResolveInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabSecurityFindingResolveInput build() {
        return new GitLabSecurityFindingResolveInput(clientMutationId, projectPath, uuid, comment);
    }
}
