package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabOrganizationDeleteInputBuilder {

    private String clientMutationId;
    private String description;
    private Upload avatar;
    private String id;

    private GitLabOrganizationDeleteInputBuilder() {}

    public static GitLabOrganizationDeleteInputBuilder builder() {
        return new GitLabOrganizationDeleteInputBuilder();
    }

    public static GitLabOrganizationDeleteInputBuilder builder(final GitLabOrganizationDeleteInput from) {
        return new GitLabOrganizationDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .avatar(from.avatar())
                .id(from.id());
    }

    public GitLabOrganizationDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationDeleteInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOrganizationDeleteInputBuilder avatar(final Upload avatar) {
        this.avatar = avatar;
        return this;
    }

    public GitLabOrganizationDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOrganizationDeleteInput build() {
        return new GitLabOrganizationDeleteInput(clientMutationId, description, avatar, id);
    }
}
