package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabOrganizationCreateInputBuilder {

    private String clientMutationId;
    private String description;
    private Upload avatar;
    private String name;
    private String path;
    private GitLabOrganizationVisibility visibility;

    private GitLabOrganizationCreateInputBuilder() {}

    public static GitLabOrganizationCreateInputBuilder builder() {
        return new GitLabOrganizationCreateInputBuilder();
    }

    public static GitLabOrganizationCreateInputBuilder builder(final GitLabOrganizationCreateInput from) {
        return new GitLabOrganizationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .avatar(from.avatar())
                .name(from.name())
                .path(from.path())
                .visibility(from.visibility());
    }

    public GitLabOrganizationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOrganizationCreateInputBuilder avatar(final Upload avatar) {
        this.avatar = avatar;
        return this;
    }

    public GitLabOrganizationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOrganizationCreateInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabOrganizationCreateInputBuilder visibility(final GitLabOrganizationVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabOrganizationCreateInput build() {
        return new GitLabOrganizationCreateInput(clientMutationId, description, avatar, name, path, visibility);
    }
}
