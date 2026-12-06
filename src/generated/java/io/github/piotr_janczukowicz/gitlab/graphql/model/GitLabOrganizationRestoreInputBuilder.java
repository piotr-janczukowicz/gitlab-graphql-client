package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationRestoreInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabOrganizationRestoreInputBuilder() {}

    public static GitLabOrganizationRestoreInputBuilder builder() {
        return new GitLabOrganizationRestoreInputBuilder();
    }

    public static GitLabOrganizationRestoreInputBuilder builder(final GitLabOrganizationRestoreInput from) {
        return new GitLabOrganizationRestoreInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabOrganizationRestoreInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationRestoreInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOrganizationRestoreInput build() {
        return new GitLabOrganizationRestoreInput(clientMutationId, id);
    }
}
