package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTagCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private String ref;
    private String message;

    private GitLabTagCreateInputBuilder() {}

    public static GitLabTagCreateInputBuilder builder() {
        return new GitLabTagCreateInputBuilder();
    }

    public static GitLabTagCreateInputBuilder builder(final GitLabTagCreateInput from) {
        return new GitLabTagCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .ref(from.ref())
                .message(from.message());
    }

    public GitLabTagCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTagCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabTagCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTagCreateInputBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabTagCreateInputBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabTagCreateInput build() {
        return new GitLabTagCreateInput(clientMutationId, projectPath, name, ref, message);
    }
}
