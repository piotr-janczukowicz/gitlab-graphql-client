package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingCreateMergeRequestInputBuilder {

    private String clientMutationId;
    private String uuid;

    private GitLabSecurityFindingCreateMergeRequestInputBuilder() {}

    public static GitLabSecurityFindingCreateMergeRequestInputBuilder builder() {
        return new GitLabSecurityFindingCreateMergeRequestInputBuilder();
    }

    public static GitLabSecurityFindingCreateMergeRequestInputBuilder builder(final GitLabSecurityFindingCreateMergeRequestInput from) {
        return new GitLabSecurityFindingCreateMergeRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .uuid(from.uuid());
    }

    public GitLabSecurityFindingCreateMergeRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingCreateMergeRequestInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingCreateMergeRequestInput build() {
        return new GitLabSecurityFindingCreateMergeRequestInput(clientMutationId, uuid);
    }
}
