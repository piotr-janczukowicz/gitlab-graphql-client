package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignManagementMoveInputBuilder {

    private String clientMutationId;
    private String id;
    private String previous;
    private String next;

    private GitLabDesignManagementMoveInputBuilder() {}

    public static GitLabDesignManagementMoveInputBuilder builder() {
        return new GitLabDesignManagementMoveInputBuilder();
    }

    public static GitLabDesignManagementMoveInputBuilder builder(final GitLabDesignManagementMoveInput from) {
        return new GitLabDesignManagementMoveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .previous(from.previous())
                .next(from.next());
    }

    public GitLabDesignManagementMoveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDesignManagementMoveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDesignManagementMoveInputBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public GitLabDesignManagementMoveInputBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public GitLabDesignManagementMoveInput build() {
        return new GitLabDesignManagementMoveInput(clientMutationId, id, previous, next);
    }
}
