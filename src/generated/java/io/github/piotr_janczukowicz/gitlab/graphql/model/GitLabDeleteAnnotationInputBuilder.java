package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDeleteAnnotationInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabDeleteAnnotationInputBuilder() {}

    public static GitLabDeleteAnnotationInputBuilder builder() {
        return new GitLabDeleteAnnotationInputBuilder();
    }

    public static GitLabDeleteAnnotationInputBuilder builder(final GitLabDeleteAnnotationInput from) {
        return new GitLabDeleteAnnotationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabDeleteAnnotationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDeleteAnnotationInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDeleteAnnotationInput build() {
        return new GitLabDeleteAnnotationInput(clientMutationId, id);
    }
}
