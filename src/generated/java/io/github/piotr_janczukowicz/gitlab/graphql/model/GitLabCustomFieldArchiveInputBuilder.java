package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomFieldArchiveInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabCustomFieldArchiveInputBuilder() {}

    public static GitLabCustomFieldArchiveInputBuilder builder() {
        return new GitLabCustomFieldArchiveInputBuilder();
    }

    public static GitLabCustomFieldArchiveInputBuilder builder(final GitLabCustomFieldArchiveInput from) {
        return new GitLabCustomFieldArchiveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabCustomFieldArchiveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomFieldArchiveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCustomFieldArchiveInput build() {
        return new GitLabCustomFieldArchiveInput(clientMutationId, id);
    }
}
