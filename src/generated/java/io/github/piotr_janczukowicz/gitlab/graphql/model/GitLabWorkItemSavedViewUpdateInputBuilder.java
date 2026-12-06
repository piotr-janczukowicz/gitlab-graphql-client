package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSavedViewUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private GitLabWorkItemSavedViewFilterInput filters;
    private GitLabJson displaySettings;
    private GitLabWorkItemSort sort;
    private Boolean privateValue;
    private Boolean isPrivate;

    private GitLabWorkItemSavedViewUpdateInputBuilder() {}

    public static GitLabWorkItemSavedViewUpdateInputBuilder builder() {
        return new GitLabWorkItemSavedViewUpdateInputBuilder();
    }

    public static GitLabWorkItemSavedViewUpdateInputBuilder builder(final GitLabWorkItemSavedViewUpdateInput from) {
        return new GitLabWorkItemSavedViewUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .filters(from.filters())
                .displaySettings(from.displaySettings())
                .sort(from.sort())
                .privateValue(from.privateValue())
                .isPrivate(from.isPrivate());
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder filters(final GitLabWorkItemSavedViewFilterInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder displaySettings(final GitLabJson displaySettings) {
        this.displaySettings = displaySettings;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder sort(final GitLabWorkItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder privateValue(final Boolean privateValue) {
        this.privateValue = privateValue;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInputBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitLabWorkItemSavedViewUpdateInput build() {
        return new GitLabWorkItemSavedViewUpdateInput(clientMutationId, id, name, description, filters, displaySettings, sort, privateValue, isPrivate);
    }
}
