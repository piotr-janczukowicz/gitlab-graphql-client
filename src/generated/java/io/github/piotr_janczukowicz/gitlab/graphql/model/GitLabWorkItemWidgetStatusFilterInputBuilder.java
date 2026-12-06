package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetStatusFilterInputBuilder {

    private String id;
    private String name;

    private GitLabWorkItemWidgetStatusFilterInputBuilder() {}

    public static GitLabWorkItemWidgetStatusFilterInputBuilder builder() {
        return new GitLabWorkItemWidgetStatusFilterInputBuilder();
    }

    public static GitLabWorkItemWidgetStatusFilterInputBuilder builder(final GitLabWorkItemWidgetStatusFilterInput from) {
        return new GitLabWorkItemWidgetStatusFilterInputBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitLabWorkItemWidgetStatusFilterInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemWidgetStatusFilterInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemWidgetStatusFilterInput build() {
        return new GitLabWorkItemWidgetStatusFilterInput(id, name);
    }
}
