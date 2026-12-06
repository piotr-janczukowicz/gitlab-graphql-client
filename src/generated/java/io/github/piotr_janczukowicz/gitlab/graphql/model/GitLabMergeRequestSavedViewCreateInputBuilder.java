package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestSavedViewCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabMergeRequestSavedViewFilterInput filters;

    private GitLabMergeRequestSavedViewCreateInputBuilder() {}

    public static GitLabMergeRequestSavedViewCreateInputBuilder builder() {
        return new GitLabMergeRequestSavedViewCreateInputBuilder();
    }

    public static GitLabMergeRequestSavedViewCreateInputBuilder builder(final GitLabMergeRequestSavedViewCreateInput from) {
        return new GitLabMergeRequestSavedViewCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .filters(from.filters());
    }

    public GitLabMergeRequestSavedViewCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMergeRequestSavedViewCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestSavedViewCreateInputBuilder filters(final GitLabMergeRequestSavedViewFilterInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabMergeRequestSavedViewCreateInput build() {
        return new GitLabMergeRequestSavedViewCreateInput(clientMutationId, name, filters);
    }
}
