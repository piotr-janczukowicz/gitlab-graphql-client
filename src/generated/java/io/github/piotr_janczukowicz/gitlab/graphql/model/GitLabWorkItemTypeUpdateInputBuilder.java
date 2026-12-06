package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemTypeUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String iconName;
    private Boolean archive;
    private String fullPath;
    private Boolean enabledByDefaultForNewNamespaces;

    private GitLabWorkItemTypeUpdateInputBuilder() {}

    public static GitLabWorkItemTypeUpdateInputBuilder builder() {
        return new GitLabWorkItemTypeUpdateInputBuilder();
    }

    public static GitLabWorkItemTypeUpdateInputBuilder builder(final GitLabWorkItemTypeUpdateInput from) {
        return new GitLabWorkItemTypeUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .iconName(from.iconName())
                .archive(from.archive())
                .fullPath(from.fullPath())
                .enabledByDefaultForNewNamespaces(from.enabledByDefaultForNewNamespaces());
    }

    public GitLabWorkItemTypeUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemTypeUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemTypeUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemTypeUpdateInputBuilder iconName(final String iconName) {
        this.iconName = iconName;
        return this;
    }

    public GitLabWorkItemTypeUpdateInputBuilder archive(final Boolean archive) {
        this.archive = archive;
        return this;
    }

    public GitLabWorkItemTypeUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWorkItemTypeUpdateInputBuilder enabledByDefaultForNewNamespaces(final Boolean enabledByDefaultForNewNamespaces) {
        this.enabledByDefaultForNewNamespaces = enabledByDefaultForNewNamespaces;
        return this;
    }

    public GitLabWorkItemTypeUpdateInput build() {
        return new GitLabWorkItemTypeUpdateInput(clientMutationId, id, name, iconName, archive, fullPath, enabledByDefaultForNewNamespaces);
    }
}
