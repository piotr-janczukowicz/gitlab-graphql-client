package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityAttributeInputBuilder {

    private String name;
    private String description;
    private String color;

    private GitLabSecurityAttributeInputBuilder() {}

    public static GitLabSecurityAttributeInputBuilder builder() {
        return new GitLabSecurityAttributeInputBuilder();
    }

    public static GitLabSecurityAttributeInputBuilder builder(final GitLabSecurityAttributeInput from) {
        return new GitLabSecurityAttributeInputBuilder()
                .name(from.name())
                .description(from.description())
                .color(from.color());
    }

    public GitLabSecurityAttributeInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSecurityAttributeInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSecurityAttributeInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabSecurityAttributeInput build() {
        return new GitLabSecurityAttributeInput(name, description, color);
    }
}
