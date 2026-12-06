package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserRevokeInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabImportSourceUserRevokeInputBuilder() {}

    public static GitLabImportSourceUserRevokeInputBuilder builder() {
        return new GitLabImportSourceUserRevokeInputBuilder();
    }

    public static GitLabImportSourceUserRevokeInputBuilder builder(final GitLabImportSourceUserRevokeInput from) {
        return new GitLabImportSourceUserRevokeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabImportSourceUserRevokeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserRevokeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabImportSourceUserRevokeInput build() {
        return new GitLabImportSourceUserRevokeInput(clientMutationId, id);
    }
}
