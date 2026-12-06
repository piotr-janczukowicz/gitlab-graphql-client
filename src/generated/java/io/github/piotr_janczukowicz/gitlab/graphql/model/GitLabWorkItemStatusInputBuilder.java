package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemStatusInputBuilder {

    private String id;
    private String name;
    private String color;
    private String description;
    private GitLabWorkItemStatusCategoryEnum category;

    private GitLabWorkItemStatusInputBuilder() {}

    public static GitLabWorkItemStatusInputBuilder builder() {
        return new GitLabWorkItemStatusInputBuilder();
    }

    public static GitLabWorkItemStatusInputBuilder builder(final GitLabWorkItemStatusInput from) {
        return new GitLabWorkItemStatusInputBuilder()
                .id(from.id())
                .name(from.name())
                .color(from.color())
                .description(from.description())
                .category(from.category());
    }

    public GitLabWorkItemStatusInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemStatusInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemStatusInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabWorkItemStatusInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemStatusInputBuilder category(final GitLabWorkItemStatusCategoryEnum category) {
        this.category = category;
        return this;
    }

    public GitLabWorkItemStatusInput build() {
        return new GitLabWorkItemStatusInput(id, name, color, description, category);
    }
}
