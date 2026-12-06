package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemTypeCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String iconName;
    private String fullPath;
    private Boolean enabledByDefaultForNewNamespaces;

    private GitLabWorkItemTypeCreateInputBuilder() {}

    public static GitLabWorkItemTypeCreateInputBuilder builder() {
        return new GitLabWorkItemTypeCreateInputBuilder();
    }

    public static GitLabWorkItemTypeCreateInputBuilder builder(final GitLabWorkItemTypeCreateInput from) {
        return new GitLabWorkItemTypeCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .iconName(from.iconName())
                .fullPath(from.fullPath())
                .enabledByDefaultForNewNamespaces(from.enabledByDefaultForNewNamespaces());
    }

    public GitLabWorkItemTypeCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemTypeCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemTypeCreateInputBuilder iconName(final String iconName) {
        this.iconName = iconName;
        return this;
    }

    public GitLabWorkItemTypeCreateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWorkItemTypeCreateInputBuilder enabledByDefaultForNewNamespaces(final Boolean enabledByDefaultForNewNamespaces) {
        this.enabledByDefaultForNewNamespaces = enabledByDefaultForNewNamespaces;
        return this;
    }

    public GitLabWorkItemTypeCreateInput build() {
        return new GitLabWorkItemTypeCreateInput(clientMutationId, name, iconName, fullPath, enabledByDefaultForNewNamespaces);
    }
}
