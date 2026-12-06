package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignManagementUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String description;

    private GitLabDesignManagementUpdateInputBuilder() {}

    public static GitLabDesignManagementUpdateInputBuilder builder() {
        return new GitLabDesignManagementUpdateInputBuilder();
    }

    public static GitLabDesignManagementUpdateInputBuilder builder(final GitLabDesignManagementUpdateInput from) {
        return new GitLabDesignManagementUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .description(from.description());
    }

    public GitLabDesignManagementUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDesignManagementUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDesignManagementUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabDesignManagementUpdateInput build() {
        return new GitLabDesignManagementUpdateInput(clientMutationId, id, description);
    }
}
