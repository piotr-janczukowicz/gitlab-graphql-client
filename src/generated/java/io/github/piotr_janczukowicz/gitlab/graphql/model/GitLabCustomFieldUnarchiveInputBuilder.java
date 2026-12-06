package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCustomFieldUnarchiveInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabCustomFieldUnarchiveInputBuilder() {}

    public static GitLabCustomFieldUnarchiveInputBuilder builder() {
        return new GitLabCustomFieldUnarchiveInputBuilder();
    }

    public static GitLabCustomFieldUnarchiveInputBuilder builder(final GitLabCustomFieldUnarchiveInput from) {
        return new GitLabCustomFieldUnarchiveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabCustomFieldUnarchiveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCustomFieldUnarchiveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCustomFieldUnarchiveInput build() {
        return new GitLabCustomFieldUnarchiveInput(clientMutationId, id);
    }
}
