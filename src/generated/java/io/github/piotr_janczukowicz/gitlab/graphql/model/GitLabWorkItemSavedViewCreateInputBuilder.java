package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSavedViewCreateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String name;
    private String description;
    private GitLabWorkItemSavedViewFilterInput filters;
    private GitLabJson displaySettings;
    private GitLabWorkItemSort sort;
    private Boolean privateValue;
    private Boolean isPrivate;

    private GitLabWorkItemSavedViewCreateInputBuilder() {}

    public static GitLabWorkItemSavedViewCreateInputBuilder builder() {
        return new GitLabWorkItemSavedViewCreateInputBuilder();
    }

    public static GitLabWorkItemSavedViewCreateInputBuilder builder(final GitLabWorkItemSavedViewCreateInput from) {
        return new GitLabWorkItemSavedViewCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .name(from.name())
                .description(from.description())
                .filters(from.filters())
                .displaySettings(from.displaySettings())
                .sort(from.sort())
                .privateValue(from.privateValue())
                .isPrivate(from.isPrivate());
    }

    public GitLabWorkItemSavedViewCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder filters(final GitLabWorkItemSavedViewFilterInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder displaySettings(final GitLabJson displaySettings) {
        this.displaySettings = displaySettings;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder sort(final GitLabWorkItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder privateValue(final Boolean privateValue) {
        this.privateValue = privateValue;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInputBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitLabWorkItemSavedViewCreateInput build() {
        return new GitLabWorkItemSavedViewCreateInput(clientMutationId, namespacePath, name, description, filters, displaySettings, sort, privateValue, isPrivate);
    }
}
