package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdServiceUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;

    private GitLabCdServiceUpdateInputBuilder() {}

    public static GitLabCdServiceUpdateInputBuilder builder() {
        return new GitLabCdServiceUpdateInputBuilder();
    }

    public static GitLabCdServiceUpdateInputBuilder builder(final GitLabCdServiceUpdateInput from) {
        return new GitLabCdServiceUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description());
    }

    public GitLabCdServiceUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdServiceUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCdServiceUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdServiceUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCdServiceUpdateInput build() {
        return new GitLabCdServiceUpdateInput(clientMutationId, id, name, description);
    }
}
