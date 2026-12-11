package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingRevertToDetectedInputBuilder {

    private String clientMutationId;
    private String uuid;
    private String comment;
    private String projectPath;

    private GitLabSecurityFindingRevertToDetectedInputBuilder() {}

    public static GitLabSecurityFindingRevertToDetectedInputBuilder builder() {
        return new GitLabSecurityFindingRevertToDetectedInputBuilder();
    }

    public static GitLabSecurityFindingRevertToDetectedInputBuilder builder(final GitLabSecurityFindingRevertToDetectedInput from) {
        return new GitLabSecurityFindingRevertToDetectedInputBuilder()
                .clientMutationId(from.clientMutationId())
                .uuid(from.uuid())
                .comment(from.comment())
                .projectPath(from.projectPath());
    }

    public GitLabSecurityFindingRevertToDetectedInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingRevertToDetectedInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingRevertToDetectedInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabSecurityFindingRevertToDetectedInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSecurityFindingRevertToDetectedInput build() {
        return new GitLabSecurityFindingRevertToDetectedInput(clientMutationId, uuid, comment, projectPath);
    }
}
