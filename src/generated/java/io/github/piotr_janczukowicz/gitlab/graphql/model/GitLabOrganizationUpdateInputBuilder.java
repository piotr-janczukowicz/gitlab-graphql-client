package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.graphql.Upload;

@Generated
public final class GitLabOrganizationUpdateInputBuilder {

    private String clientMutationId;
    private String description;
    private Upload avatar;
    private String id;
    private String name;
    private String path;
    private GitLabOrganizationVisibility visibility;
    private Boolean policyStoreExperimentEnabled;

    private GitLabOrganizationUpdateInputBuilder() {}

    public static GitLabOrganizationUpdateInputBuilder builder() {
        return new GitLabOrganizationUpdateInputBuilder();
    }

    public static GitLabOrganizationUpdateInputBuilder builder(final GitLabOrganizationUpdateInput from) {
        return new GitLabOrganizationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .avatar(from.avatar())
                .id(from.id())
                .name(from.name())
                .path(from.path())
                .visibility(from.visibility())
                .policyStoreExperimentEnabled(from.policyStoreExperimentEnabled());
    }

    public GitLabOrganizationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrganizationUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOrganizationUpdateInputBuilder avatar(final Upload avatar) {
        this.avatar = avatar;
        return this;
    }

    public GitLabOrganizationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOrganizationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOrganizationUpdateInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabOrganizationUpdateInputBuilder visibility(final GitLabOrganizationVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabOrganizationUpdateInputBuilder policyStoreExperimentEnabled(final Boolean policyStoreExperimentEnabled) {
        this.policyStoreExperimentEnabled = policyStoreExperimentEnabled;
        return this;
    }

    public GitLabOrganizationUpdateInput build() {
        return new GitLabOrganizationUpdateInput(clientMutationId, description, avatar, id, name, path, visibility, policyStoreExperimentEnabled);
    }
}
