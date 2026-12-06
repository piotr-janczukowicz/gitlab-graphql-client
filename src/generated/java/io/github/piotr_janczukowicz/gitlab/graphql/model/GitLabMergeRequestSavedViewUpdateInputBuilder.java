package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestSavedViewUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabMergeRequestSavedViewFilterInput filters;
    private String name;

    private GitLabMergeRequestSavedViewUpdateInputBuilder() {}

    public static GitLabMergeRequestSavedViewUpdateInputBuilder builder() {
        return new GitLabMergeRequestSavedViewUpdateInputBuilder();
    }

    public static GitLabMergeRequestSavedViewUpdateInputBuilder builder(final GitLabMergeRequestSavedViewUpdateInput from) {
        return new GitLabMergeRequestSavedViewUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .filters(from.filters())
                .name(from.name());
    }

    public GitLabMergeRequestSavedViewUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSavedViewUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestSavedViewUpdateInputBuilder filters(final GitLabMergeRequestSavedViewFilterInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabMergeRequestSavedViewUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestSavedViewUpdateInput build() {
        return new GitLabMergeRequestSavedViewUpdateInput(clientMutationId, id, filters, name);
    }
}
