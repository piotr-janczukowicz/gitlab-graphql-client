package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityAttributeUpdateInputBuilder {

    private String clientMutationId;
    private String color;
    private String description;
    private String id;
    private String name;

    private GitLabSecurityAttributeUpdateInputBuilder() {}

    public static GitLabSecurityAttributeUpdateInputBuilder builder() {
        return new GitLabSecurityAttributeUpdateInputBuilder();
    }

    public static GitLabSecurityAttributeUpdateInputBuilder builder(final GitLabSecurityAttributeUpdateInput from) {
        return new GitLabSecurityAttributeUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .color(from.color())
                .description(from.description())
                .id(from.id())
                .name(from.name());
    }

    public GitLabSecurityAttributeUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityAttributeUpdateInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabSecurityAttributeUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSecurityAttributeUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSecurityAttributeUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSecurityAttributeUpdateInput build() {
        return new GitLabSecurityAttributeUpdateInput(clientMutationId, color, description, id, name);
    }
}
