package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLifecycleDeleteInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String id;

    private GitLabLifecycleDeleteInputBuilder() {}

    public static GitLabLifecycleDeleteInputBuilder builder() {
        return new GitLabLifecycleDeleteInputBuilder();
    }

    public static GitLabLifecycleDeleteInputBuilder builder(final GitLabLifecycleDeleteInput from) {
        return new GitLabLifecycleDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .id(from.id());
    }

    public GitLabLifecycleDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLifecycleDeleteInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabLifecycleDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabLifecycleDeleteInput build() {
        return new GitLabLifecycleDeleteInput(clientMutationId, namespacePath, id);
    }
}
