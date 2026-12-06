package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdApplicationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;

    private GitLabCdApplicationUpdateInputBuilder() {}

    public static GitLabCdApplicationUpdateInputBuilder builder() {
        return new GitLabCdApplicationUpdateInputBuilder();
    }

    public static GitLabCdApplicationUpdateInputBuilder builder(final GitLabCdApplicationUpdateInput from) {
        return new GitLabCdApplicationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description());
    }

    public GitLabCdApplicationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdApplicationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCdApplicationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdApplicationUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdApplicationUpdateInput build() {
        return new GitLabCdApplicationUpdateInput(clientMutationId, id, name, description);
    }
}
