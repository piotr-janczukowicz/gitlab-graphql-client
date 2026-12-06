package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationUserDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabOrganizationUserDeleteInputBuilder() {}

    public static GitLabOrganizationUserDeleteInputBuilder builder() {
        return new GitLabOrganizationUserDeleteInputBuilder();
    }

    public static GitLabOrganizationUserDeleteInputBuilder builder(final GitLabOrganizationUserDeleteInput from) {
        return new GitLabOrganizationUserDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabOrganizationUserDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationUserDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOrganizationUserDeleteInput build() {
        return new GitLabOrganizationUserDeleteInput(clientMutationId, id);
    }
}
