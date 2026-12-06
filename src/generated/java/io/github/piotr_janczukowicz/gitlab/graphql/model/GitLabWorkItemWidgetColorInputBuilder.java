package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetColorInputBuilder {

    private String color;

    private GitLabWorkItemWidgetColorInputBuilder() {}

    public static GitLabWorkItemWidgetColorInputBuilder builder() {
        return new GitLabWorkItemWidgetColorInputBuilder();
    }

    public static GitLabWorkItemWidgetColorInputBuilder builder(final GitLabWorkItemWidgetColorInput from) {
        return new GitLabWorkItemWidgetColorInputBuilder()
                .color(from.color());
    }

    public GitLabWorkItemWidgetColorInputBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabWorkItemWidgetColorInput build() {
        return new GitLabWorkItemWidgetColorInput(color);
    }
}
