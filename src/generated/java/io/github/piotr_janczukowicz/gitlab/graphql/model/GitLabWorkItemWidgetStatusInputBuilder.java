package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetStatusInputBuilder {

    private String status;
    private String name;

    private GitLabWorkItemWidgetStatusInputBuilder() {}

    public static GitLabWorkItemWidgetStatusInputBuilder builder() {
        return new GitLabWorkItemWidgetStatusInputBuilder();
    }

    public static GitLabWorkItemWidgetStatusInputBuilder builder(final GitLabWorkItemWidgetStatusInput from) {
        return new GitLabWorkItemWidgetStatusInputBuilder()
                .status(from.status())
                .name(from.name());
    }

    public GitLabWorkItemWidgetStatusInputBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabWorkItemWidgetStatusInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabWorkItemWidgetStatusInput build() {
        return new GitLabWorkItemWidgetStatusInput(status, name);
    }
}
